package com.ltech.controlepresenca.data

import androidx.room.*
import com.ltech.controlepresenca.model.Funcionario
import kotlinx.coroutines.flow.Flow

@Dao
interface FuncionarioDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserir(funcionario: Funcionario)

    @Query("SELECT * FROM funcionarios ORDER BY nome")
    fun listar(): Flow<List<Funcionario>>

    @Delete
    suspend fun deletar(funcionario: Funcionario)
}