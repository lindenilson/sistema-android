package com.ltech.controlepresenca.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "presencas")
data class Presenca(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val funcionarioId: Int,
    val dataHora: Long,
    val tipo: String // "ENTRADA" ou "SAIDA"
)