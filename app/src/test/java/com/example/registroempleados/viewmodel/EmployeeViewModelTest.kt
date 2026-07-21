package com.example.registroempleados.viewmodel

import com.example.registroempleados.ui.state.EmployeeFormField
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class EmployeeViewModelTest {
    @Test
    fun `registra un empleado válido y limpia el formulario`() {
        val viewModel = EmployeeViewModel(idGenerator = { "employee-1" })
        fillValidForm(viewModel, fullName = "Laura Gómez")

        viewModel.registerEmployee()

        val state = viewModel.uiState.value
        assertEquals(1, state.employees.size)
        assertEquals("employee-1", state.employees.single().id)
        assertEquals("Laura Gómez", state.employees.single().fullName)
        assertEquals("", state.form.fullName)
        assertEquals("", state.form.salary)
    }

    @Test
    fun `un formulario inválido no agrega empleados`() {
        val viewModel = EmployeeViewModel(idGenerator = { "unused" })
        viewModel.updateField(EmployeeFormField.FULL_NAME, "Solo nombre")

        viewModel.registerEmployee()

        val state = viewModel.uiState.value
        assertTrue(state.employees.isEmpty())
        assertEquals("El cargo es obligatorio", state.form.errors.position)
        assertEquals("El salario es obligatorio", state.form.errors.salary)
    }

    @Test
    fun `elimina por identificador estable y conserva los demás empleados`() {
        val ids = ArrayDeque(listOf("employee-1", "employee-2"))
        val viewModel = EmployeeViewModel(idGenerator = { ids.removeFirst() })
        fillValidForm(viewModel, fullName = "Primera Persona")
        viewModel.registerEmployee()
        fillValidForm(viewModel, fullName = "Segunda Persona")
        viewModel.registerEmployee()

        viewModel.deleteEmployee("employee-1")

        val remaining = viewModel.uiState.value.employees
        assertEquals(1, remaining.size)
        assertEquals("employee-2", remaining.single().id)
        assertEquals("Segunda Persona", remaining.single().fullName)
    }

    @Test
    fun `eliminar un identificador inexistente no modifica la lista`() {
        val viewModel = EmployeeViewModel(idGenerator = { "employee-1" })
        fillValidForm(viewModel, fullName = "Empleado Permanente")
        viewModel.registerEmployee()

        viewModel.deleteEmployee("employee-inexistente")

        val employees = viewModel.uiState.value.employees
        assertEquals(1, employees.size)
        assertEquals("employee-1", employees.single().id)
    }

    private fun fillValidForm(viewModel: EmployeeViewModel, fullName: String) {
        viewModel.updateField(EmployeeFormField.FULL_NAME, fullName)
        viewModel.updateField(EmployeeFormField.POSITION, "Desarrollador")
        viewModel.updateField(EmployeeFormField.DEPARTMENT, "Tecnología")
        viewModel.updateField(EmployeeFormField.SALARY, "6500,50")
        viewModel.updateField(EmployeeFormField.HIRE_DATE, "15/01/2025")
    }
}
