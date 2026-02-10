package com.ltech.controlepresenca.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "funcionarios")
data class Funcionario(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nome: String,
    val funcao: String
)