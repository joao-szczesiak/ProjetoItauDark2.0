package com.example.myapplication.ui.extrato

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.myapplication.data.local.Transacao
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ExtratoScreen(
    navController: NavHostController,
    viewModel: ExtratoViewModel = viewModel()
) {
    val transacoes by viewModel.listaDeTransacoes.collectAsState()
    var mostrarDialog by remember { mutableStateOf(false) }
    var transacaoParaEditar by remember { mutableStateOf<Transacao?>(null) }

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Voltar")
                }
                Text("Extrato", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            }
            IconButton(onClick = {
                transacaoParaEditar = null
                mostrarDialog = true
            }) {
                Icon(Icons.Default.Add, contentDescription = "Adicionar Transação")
            }
        }

        if (transacoes.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Nenhuma transação. Adicione uma no '+'")
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(16.dp)
            ) {
                items(transacoes) { transacao ->
                    TransacaoItem(
                        transacao = transacao,
                        onClick = {
                            transacaoParaEditar = transacao
                            mostrarDialog = true
                        }
                    )
                }
            }
        }
    }

    if (mostrarDialog) {
        TransacaoDialog(
            transacaoParaEditar = transacaoParaEditar,
            onDismiss = { mostrarDialog = false },
            onConfirm = { transacao ->
                if (transacaoParaEditar == null) {
                    viewModel.inserirTransacao(transacao)
                } else {
                    viewModel.atualizarTransacao(transacao)
                }
                mostrarDialog = false
            },
            onDelete = { transacao ->
                viewModel.deletarTransacao(transacao)
                mostrarDialog = false
            }
        )
    }
}

@Composable
fun TransacaoItem(transacao: Transacao, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp)
    ) {
        Text(transacao.titulo, fontWeight = FontWeight.SemiBold, fontSize = 16.sp, color = Color.Black)
        Text(transacao.descricao, fontSize = 14.sp, color = Color.Gray)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(transacao.date, fontSize = 12.sp, color = Color.Gray)
            Text(
                text = if (transacao.isDebito) "- ${transacao.quantia}" else "+ ${transacao.quantia}",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = if (transacao.isDebito) Color(0xFFE53935) else Color(0xFF43A047)
            )
        }
    }
    Divider(color = Color.LightGray, thickness = 0.5.dp, modifier = Modifier.padding(top = 8.dp))
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransacaoDialog(
    transacaoParaEditar: Transacao?,
    onDismiss: () -> Unit,
    onConfirm: (Transacao) -> Unit,
    onDelete: (Transacao) -> Unit
) {
    var titulo by remember { mutableStateOf(transacaoParaEditar?.titulo ?: "") }
    var descricao by remember { mutableStateOf(transacaoParaEditar?.descricao ?: "") }
    var quantia by remember { mutableStateOf(transacaoParaEditar?.quantia?.replace("R$ ", "") ?: "") }
    var isDebito by remember { mutableStateOf(transacaoParaEditar?.isDebito ?: true) }

    Dialog(onDismissRequest = onDismiss) {
        Card(shape = RoundedCornerShape(16.dp)) {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = if (transacaoParaEditar == null) "Nova Transação" else "Editar Transação",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
                OutlinedTextField(value = titulo, onValueChange = { titulo = it }, label = { Text("Título") })
                OutlinedTextField(value = descricao, onValueChange = { descricao = it }, label = { Text("Descrição") })
                OutlinedTextField(
                    value = quantia,
                    onValueChange = { quantia = it },
                    label = { Text("Valor (Ex: 25,50)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.align(Alignment.CenterHorizontally)) {
                    Text("Despesa")
                    Spacer(Modifier.width(8.dp))
                    Switch(checked = !isDebito, onCheckedChange = { isDebito = !it })
                    Spacer(Modifier.width(8.dp))
                    Text("Receita")
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    if (transacaoParaEditar != null) {
                        Button(
                            onClick = { onDelete(transacaoParaEditar) },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                        ) { Text("Excluir") }
                    } else {
                        Spacer(Modifier)
                    }
                    Row {
                        TextButton(onClick = onDismiss) { Text("Cancelar") }
                        Button(onClick = {
                            val sdf = SimpleDateFormat("dd 'de' MMMM", Locale("pt", "BR"))
                            val transacaoFinal = transacaoParaEditar?.copy(
                                titulo = titulo,
                                descricao = descricao,
                                quantia = "R$ $quantia",
                                isDebito = isDebito
                            ) ?: Transacao(
                                titulo = titulo,
                                descricao = descricao,
                                quantia = "R$ $quantia",
                                date = sdf.format(Date()),
                                isDebito = isDebito
                            )
                            onConfirm(transacaoFinal)
                        }) { Text("Salvar") }
                    }
                }
            }
        }
    }
}