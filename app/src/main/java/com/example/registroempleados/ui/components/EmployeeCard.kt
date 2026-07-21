package com.example.registroempleados.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.registroempleados.model.Employee
import java.time.format.DateTimeFormatter
import java.util.Locale

private data class EmployeeDetail(
    val label: String,
    val value: String,
)

private val displayDateFormatter = DateTimeFormatter.ofPattern("dd/MM/uuuu", Locale.ROOT)

@Composable
fun EmployeeCard(
    employee: Employee,
    onDelete: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val details = listOf(
        EmployeeDetail("Cargo", employee.position),
        EmployeeDetail("Departamento", employee.department),
        EmployeeDetail("Salario", employee.salary.stripTrailingZeros().toPlainString()),
        EmployeeDetail("Fecha de contratación", employee.hireDate.format(displayDateFormatter)),
    )

    ElevatedCard(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Text(
                text = employee.fullName,
                modifier = Modifier.padding(horizontal = 18.dp),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface,
            )

            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 18.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                items(details, key = { it.label }) { detail ->
                    EmployeeDetailSurface(detail)
                }
            }

            OutlinedButton(
                onClick = { onDelete(employee.id) },
                modifier = Modifier
                    .align(Alignment.End)
                    .padding(horizontal = 18.dp),
            ) {
                Text("Eliminar")
            }
        }
    }
}

@Composable
private fun EmployeeDetailSurface(detail: EmployeeDetail) {
    Surface(
        modifier = Modifier.widthIn(min = 142.dp),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.secondaryContainer,
        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Text(
                text = detail.label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.78f),
            )
            Text(
                text = detail.value,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium,
            )
        }
    }
}
