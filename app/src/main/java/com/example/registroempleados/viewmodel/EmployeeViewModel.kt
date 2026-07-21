package com.example.registroempleados.viewmodel

import androidx.lifecycle.ViewModel
import com.example.registroempleados.model.Employee
import com.example.registroempleados.ui.state.EmployeeFormField
import com.example.registroempleados.ui.state.EmployeeFormState
import com.example.registroempleados.ui.state.EmployeeUiState
import com.example.registroempleados.validation.EmployeeValidator
import java.util.UUID
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class EmployeeViewModel(
    private val idGenerator: () -> String = { UUID.randomUUID().toString() },
) : ViewModel() {
    private val _uiState = MutableStateFlow(EmployeeUiState())
    val uiState: StateFlow<EmployeeUiState> = _uiState.asStateFlow()

    fun updateField(field: EmployeeFormField, value: String) {
        _uiState.update { current ->
            val form = current.form
            current.copy(
                form = when (field) {
                    EmployeeFormField.FULL_NAME -> form.copy(
                        fullName = value,
                        errors = form.errors.copy(fullName = null),
                    )
                    EmployeeFormField.POSITION -> form.copy(
                        position = value,
                        errors = form.errors.copy(position = null),
                    )
                    EmployeeFormField.DEPARTMENT -> form.copy(
                        department = value,
                        errors = form.errors.copy(department = null),
                    )
                    EmployeeFormField.SALARY -> form.copy(
                        salary = value,
                        errors = form.errors.copy(salary = null),
                    )
                    EmployeeFormField.HIRE_DATE -> form.copy(
                        hireDate = value,
                        errors = form.errors.copy(hireDate = null),
                    )
                },
            )
        }
    }

    fun registerEmployee() {
        _uiState.update { current ->
            val result = EmployeeValidator.validate(current.form)
            val data = result.data

            if (data == null) {
                current.copy(form = current.form.copy(errors = result.errors))
            } else {
                val employee = Employee(
                    id = idGenerator(),
                    fullName = data.fullName,
                    position = data.position,
                    department = data.department,
                    salary = data.salary,
                    hireDate = data.hireDate,
                )
                current.copy(
                    form = EmployeeFormState(),
                    employees = current.employees + employee,
                )
            }
        }
    }

    fun deleteEmployee(employeeId: String) {
        _uiState.update { current ->
            current.copy(
                employees = current.employees.filterNot { it.id == employeeId },
            )
        }
    }
}
