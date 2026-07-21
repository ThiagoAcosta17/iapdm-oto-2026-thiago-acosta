package com.example.registroempleados.ui.state

import com.example.registroempleados.model.Employee

data class EmployeeUiState(
    val form: EmployeeFormState = EmployeeFormState(),
    val employees: List<Employee> = emptyList(),
)

data class EmployeeFormState(
    val fullName: String = "",
    val position: String = "",
    val department: String = "",
    val salary: String = "",
    val hireDate: String = "",
    val errors: EmployeeFormErrors = EmployeeFormErrors(),
)

data class EmployeeFormErrors(
    val fullName: String? = null,
    val position: String? = null,
    val department: String? = null,
    val salary: String? = null,
    val hireDate: String? = null,
)

enum class EmployeeFormField {
    FULL_NAME,
    POSITION,
    DEPARTMENT,
    SALARY,
    HIRE_DATE,
}
