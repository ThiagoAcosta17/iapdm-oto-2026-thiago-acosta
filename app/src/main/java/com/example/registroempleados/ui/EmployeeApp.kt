package com.example.registroempleados.ui

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.registroempleados.model.Employee
import com.example.registroempleados.ui.components.EmployeeCard
import com.example.registroempleados.ui.components.EmployeeForm
import com.example.registroempleados.ui.state.EmployeeFormField
import com.example.registroempleados.ui.state.EmployeeFormState
import com.example.registroempleados.ui.state.EmployeeUiState
import com.example.registroempleados.ui.theme.RegistroEmpleadosTheme
import com.example.registroempleados.viewmodel.EmployeeViewModel
import java.math.BigDecimal
import java.time.LocalDate

@Composable
fun EmployeeApp(viewModel: EmployeeViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    EmployeeScreen(
        uiState = uiState,
        onFieldChange = viewModel::updateField,
        onRegister = viewModel::registerEmployee,
        onDelete = viewModel::deleteEmployee,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmployeeScreen(
    uiState: EmployeeUiState,
    onFieldChange: (EmployeeFormField, String) -> Unit,
    onRegister: () -> Unit,
    onDelete: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Registro de Empleados") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                ),
            )
        },
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter,
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 840.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                item(key = "employee-form") {
                    EmployeeForm(
                        form = uiState.form,
                        onFieldChange = onFieldChange,
                        onRegister = onRegister,
                        modifier = Modifier.padding(18.dp),
                    )
                }

                item(key = "employee-list-title") {
                    Text(
                        text = "Empleados registrados",
                        style = MaterialTheme.typography.titleLarge,
                    )
                }

                if (uiState.employees.isEmpty()) {
                    item(key = "empty-state") {
                        Card {
                            Text(
                                text = "No hay empleados registrados",
                                modifier = Modifier.padding(20.dp),
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                } else {
                    items(
                        items = uiState.employees,
                        key = { employee -> employee.id },
                    ) { employee ->
                        EmployeeCard(
                            employee = employee,
                            onDelete = onDelete,
                        )
                    }
                }
            }
        }
    }
}

private val previewState = EmployeeUiState(
    form = EmployeeFormState(),
    employees = listOf(
        Employee(
            id = "preview-1",
            fullName = "María González",
            position = "Analista de operaciones",
            department = "Administración",
            salary = BigDecimal("4850000"),
            hireDate = LocalDate.of(2024, 3, 18),
        ),
        Employee(
            id = "preview-2",
            fullName = "Carlos Benítez",
            position = "Desarrollador Android",
            department = "Tecnología",
            salary = BigDecimal("7200.50"),
            hireDate = LocalDate.of(2025, 8, 4),
        ),
    ),
)

@Preview(name = "Tema claro", showBackground = true, widthDp = 412, heightDp = 892)
@Composable
private fun EmployeeScreenLightPreview() {
    RegistroEmpleadosTheme(darkTheme = false) {
        EmployeeScreen(
            uiState = previewState,
            onFieldChange = { _, _ -> },
            onRegister = {},
            onDelete = {},
        )
    }
}

@Preview(
    name = "Tema oscuro",
    showBackground = true,
    widthDp = 412,
    heightDp = 892,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun EmployeeScreenDarkPreview() {
    RegistroEmpleadosTheme(darkTheme = true) {
        EmployeeScreen(
            uiState = previewState,
            onFieldChange = { _, _ -> },
            onRegister = {},
            onDelete = {},
        )
    }
}
