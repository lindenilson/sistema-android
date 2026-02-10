package com.ltech.controlepresenca

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ltech.controlepresenca.model.Funcionario
import com.ltech.controlepresenca.ui.FuncionarioViewModel
import com.ltech.controlepresenca.ui.PresencaViewModel
import com.ltech.controlepresenca.ui.theme.ControlePresencaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ControlePresencaTheme {
                TelaPresenca()
            }
        }
    }
}

@Composable
fun TelaFuncionarios(viewModel: FuncionarioViewModel = viewModel()) {
    var nome by remember { mutableStateOf("") }
    var funcao by remember { mutableStateOf("") }

    val lista by viewModel.funcionarios.collectAsState()

    Column(modifier = Modifier.padding(16.dp)) {

        OutlinedTextField(
            value = nome,
            onValueChange = { nome = it },
            label = { Text("Nome") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = funcao,
            onValueChange = { funcao = it },
            label = { Text("Função") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                if (nome.isNotBlank() && funcao.isNotBlank()) {
                    viewModel.salvar(nome, funcao)
                    nome = ""
                    funcao = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Salvar")
        }

        Spacer(modifier = Modifier.height(16.dp))

        lista.forEach {
            Text("• ${it.nome} - ${it.funcao}")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TelaFuncionariosPreview() {
    ControlePresencaTheme {
        TelaFuncionarios()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaPresenca(
    viewModel: PresencaViewModel = viewModel()
) {
    val funcionarios by viewModel.funcionarios.collectAsState()
    val presencas by viewModel.presencas.collectAsState()

    var expanded by remember { mutableStateOf(false) }
    var funcionarioSelecionado by remember { mutableStateOf<Funcionario?>(null) }

    Column(modifier = Modifier.padding(16.dp)) {

        Text("Controle de Presença", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(12.dp))

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {

            OutlinedTextField(
                value = funcionarioSelecionado?.nome ?: "Selecione um funcionário",
                onValueChange = {},
                readOnly = true,
                label = { Text("Funcionário") },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor()
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                funcionarios.forEach { func ->
                    DropdownMenuItem(
                        text = { Text(func.nome) },
                        onClick = {
                            funcionarioSelecionado = func
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                funcionarioSelecionado?.let {
                    viewModel.baterPonto(it.id, "ENTRADA")
                }
            },
            enabled = funcionarioSelecionado != null,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Bater Entrada")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                funcionarioSelecionado?.let {
                    viewModel.baterPonto(it.id, "SAÍDA")
                }
            },
            enabled = funcionarioSelecionado != null,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Bater Saída")
        }

        Spacer(modifier = Modifier.height(16.dp))

        presencas.forEach {
            Text(
                "• ${it.nome} - ${it.tipo} - ${
                    java.text.SimpleDateFormat("dd/MM HH:mm").format(java.util.Date(it.dataHora))
                }"
            )
        }

    }
}



