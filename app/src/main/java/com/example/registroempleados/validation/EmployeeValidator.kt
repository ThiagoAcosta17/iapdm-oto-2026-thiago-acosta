package com.example.registroempleados.validation

import com.example.registroempleados.ui.state.EmployeeFormErrors
import com.example.registroempleados.ui.state.EmployeeFormState
import java.math.BigDecimal
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import java.time.format.ResolverStyle
import java.util.Locale

data class ValidatedEmployeeData(
    val fullName: String,
    val position: String,
    val department: String,
    val salary: BigDecimal,
    val hireDate: LocalDate,
)

data class EmployeeValidationResult(
    val data: ValidatedEmployeeData?,
    val errors: EmployeeFormErrors,
) {
    val isValid: Boolean = data != null
}

object EmployeeValidator {
    private val dateFormatter = DateTimeFormatter
        .ofPattern("dd/MM/uuuu", Locale.ROOT)
        .withResolverStyle(ResolverStyle.STRICT)

    fun validate(form: EmployeeFormState): EmployeeValidationResult {
        val fullName = form.fullName.trim()
        val position = form.position.trim()
        val department = form.department.trim()
        val salaryText = form.salary.trim()
        val hireDateText = form.hireDate.trim()

        val salary = salaryText
            .takeIf { it.isNotEmpty() }
            ?.replace(',', '.')
            ?.toBigDecimalOrNull()

        val hireDate = try {
            hireDateText.takeIf { it.isNotEmpty() }?.let {
                LocalDate.parse(it, dateFormatter)
            }
        } catch (_: DateTimeParseException) {
            null
        }

        val errors = EmployeeFormErrors(
            fullName = if (fullName.isEmpty()) "El nombre completo es obligatorio" else null,
            position = if (position.isEmpty()) "El cargo es obligatorio" else null,
            department = if (department.isEmpty()) "El departamento es obligatorio" else null,
            salary = when {
                salaryText.isEmpty() -> "El salario es obligatorio"
                salary == null -> "Ingresa un salario numérico válido"
                salary <= BigDecimal.ZERO -> "El salario debe ser mayor que cero"
                else -> null
            },
            hireDate = when {
                hireDateText.isEmpty() -> "La fecha de contratación es obligatoria"
                hireDate == null -> "Usa una fecha válida con formato DD/MM/AAAA"
                else -> null
            },
        )

        val isValid = listOf(
            errors.fullName,
            errors.position,
            errors.department,
            errors.salary,
            errors.hireDate,
        ).all { it == null }

        val data = if (isValid) {
            ValidatedEmployeeData(
                fullName = fullName,
                position = position,
                department = department,
                salary = requireNotNull(salary).stripTrailingZeros(),
                hireDate = requireNotNull(hireDate),
            )
        } else {
            null
        }

        return EmployeeValidationResult(data = data, errors = errors)
    }
}
