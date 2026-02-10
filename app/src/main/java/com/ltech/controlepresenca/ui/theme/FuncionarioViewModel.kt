package com.ltech.controlepresenca.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.ltech.controlepresenca.data.AppDatabase
import com.ltech.controlepresenca.model.Funcionario
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FuncionarioViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getInstance(application).funcionarioDao()

    val funcionarios = dao.listar()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun salvar(nome: String, funcao: String) {
        viewModelScope.launch {
            dao.inserir(Funcionario(nome = nome, funcao = funcao))
        }
    }
}