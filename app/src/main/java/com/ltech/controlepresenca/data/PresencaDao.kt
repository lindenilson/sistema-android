package com.ltech.controlepresenca.data

import androidx.room.*
import com.ltech.controlepresenca.model.Presenca
import kotlinx.coroutines.flow.Flow

@Dao
interface PresencaDao {

    @Insert
    suspend fun inserir(presenca: Presenca)

    @Query("""
        SELECT p.id, p.funcionarioId, f.nome, p.dataHora, p.tipo
        FROM presencas p
        INNER JOIN funcionarios f ON f.id = p.funcionarioId
        ORDER BY p.dataHora DESC
    """)
    fun listarComFuncionario(): Flow<List<PresencaComFuncionario>>
}
