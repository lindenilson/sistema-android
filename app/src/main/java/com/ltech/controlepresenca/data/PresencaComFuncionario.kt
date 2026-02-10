package com.ltech.controlepresenca.data

data class PresencaComFuncionario(
    val id: Int,
    val funcionarioId: Int,
    val nome: String,
    val dataHora: Long,
    val tipo: String
)