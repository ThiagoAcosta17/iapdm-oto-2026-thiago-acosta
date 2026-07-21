package com.example.registroempleados.validation

import com.example.registroempleados.ui.state.EmployeeFormState
import java.math.BigDecimal
import java.time.LocalDate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class EmployeeValidatorTest {
    @Test
    fun `acepta un registro válido con separador decimal punto`() {
        val result = EmployeeValidator.validate(validForm(salary = "4500.75"))

        assertTrue(result.isValid)
        assertEquals(BigDecimal("4500.75"), result.data?.salary)
        assertEquals(LocalDate.of(2024, 2, 29), result.data?.hireDate)
    }

    @Test
    fun `acepta coma como separador decimal`() {
        val result = EmployeeValidator.validate(validForm(salary = "4500,75"))

        assertTrue(result.isValid)
        assertEquals(BigDecimal("4500.75"), result.data?.salary)
    }

    @Test
    fun `rechaza todos los campos vacíos y señala cada campo`() {
        val result = EmployeeValidator.validate(EmployeeFormState())

        assertFalse(result.isValid)
        assertNull(result.data)
        assertNotNull(result.errors.fullName)
        assertNotNull(result.errors.position)
        assertNotNull(result.errors.department)
        assertNotNull(result.errors.salary)
        assertNotNull(result.errors.hireDate)
    }

    @Test
    fun `rechaza un salario no numérico`() {
        val result = EmployeeValidator.validate(validForm(salary = "cuatro mil"))

        assertFalse(result.isValid)
        assertEquals("Ingresa un salario numérico válido", result.errors.salary)
    }

    @Test
    fun `rechaza salarios cero y negativos`() {
        listOf("0", "0,00", "-1", "-250.50").forEach { salary ->
            val result = EmployeeValidator.validate(validForm(salary = salary))

            assertFalse("El salario $salary debía rechazarse", result.isValid)
            assertEquals("El salario debe ser mayor que cero", result.errors.salary)
        }
    }

    @Test
    fun `rechaza fechas inexistentes y formatos diferentes`() {
        listOf("31/02/2025", "29/02/2023", "2025-01-15", "1/1/2025").forEach { date ->
            val result = EmployeeValidator.validate(validForm(hireDate = date))

            assertFalse("La fecha $date debía rechazarse", result.isValid)
            assertEquals("Usa una fecha válida con formato DD/MM/AAAA", result.errors.hireDate)
        }
    }

    private fun validForm(
        salary: String = "4500",
        hireDate: String = "29/02/2024",
    ) = EmployeeFormState(
        fullName = "Ana Martínez",
        position = "Analista",
        department = "Finanzas",
        salary = salary,
        hireDate = hireDate,
    )
}
