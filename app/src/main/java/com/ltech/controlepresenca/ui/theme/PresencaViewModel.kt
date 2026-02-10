package com.ltech.controlepresenca.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.ltech.controlepresenca.data.AppDatabase
import com.ltech.controlepresenca.model.Presenca
import com.ltech.controlepresenca.data.PresencaComFuncionario
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PresencaViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getInstance(application)
    private val presencaDao = db.presencaDao()
    private val funcionarioDao = db.funcionarioDao()

    val presencas = presencaDao.listarComFuncionario()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())



    val funcionarios = funcionarioDao.listar()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun baterPonto(funcionarioId: Int, tipo: String) {
        viewModelScope.launch {
            presencaDao.inserir(
                Presenca(
                    funcionarioId = funcionarioId,
                    dataHora = System.currentTimeMillis(),
                    tipo = tipo
                )
            )
        }
    }
}
