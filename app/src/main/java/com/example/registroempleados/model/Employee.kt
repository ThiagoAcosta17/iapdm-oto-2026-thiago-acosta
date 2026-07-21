package com.example.registroempleados.model

import java.math.BigDecimal
import java.time.LocalDate

data class Employee(
    val id: String,
    val fullName: String,
    val position: String,
    val department: String,
    val salary: BigDecimal,
    val hireDate: LocalDate,
)
