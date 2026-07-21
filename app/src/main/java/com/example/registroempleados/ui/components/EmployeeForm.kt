package com.example.registroempleados.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.registroempleados.ui.state.EmployeeFormField
import com.example.registroempleados.ui.state.EmployeeFormState

@Composable
fun EmployeeForm(
    form: EmployeeFormState,
    onFieldChange: (EmployeeFormField, String) -> Unit,
    onRegister: () -> Unit,
    modifier: Modifier = Modifier,
) {
    ElevatedCard(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(
                    text = "Nuevo empleado",
                    style = MaterialTheme.typography.headlineSmall,
                )
                Text(
                    text = "Completa todos los datos para registrarlo.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            EmployeeTextField(
                value = form.fullName,
                onValueChange = { onFieldChange(EmployeeFormField.FULL_NAME, it) },
                label = "Nombre completo",
                error = form.errors.fullName,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
            )
            EmployeeTextField(
                value = form.position,
                onValueChange = { onFieldChange(EmployeeFormField.POSITION, it) },
                label = "Cargo",
                error = form.errors.position,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
            )
            EmployeeTextField(
                value = form.department,
                onValueChange = { onFieldChange(EmployeeFormField.DEPARTMENT, it) },
                label = "Departamento",
                error = form.errors.department,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
            )
            EmployeeTextField(
                value = form.salary,
                onValueChange = { onFieldChange(EmployeeFormField.SALARY, it) },
                label = "Salario",
                error = form.errors.salary,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Decimal,
                    imeAction = ImeAction.Next,
                ),
            )
            EmployeeTextField(
                value = form.hireDate,
                onValueChange = { onFieldChange(EmployeeFormField.HIRE_DATE, it) },
                label = "Fecha de contratación (DD/MM/AAAA)",
                error = form.errors.hireDate,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Done,
                ),
                keyboardActions = KeyboardActions(onDone = { onRegister() }),
            )

            Button(
                onClick = onRegister,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Registrar empleado")
            }
        }
    }
}

@Composable
private fun EmployeeTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    error: String?,
    keyboardOptions: KeyboardOptions,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        isError = error != null,
        supportingText = error?.let { message ->
            { Text(message) }
        },
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
    )
}
