package com.example.myapplication.ui.cartoes

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.ShoppingCart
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
import com.example.myapplication.data.local.Cartao
import kotlinx.coroutines.launch

@Composable
fun CartoesScreen(
    navController: NavHostController,
    viewModel: CartoesViewModel = viewModel() // Pega o ViewModel
) {
    // --- LÓGICA E ESTADO ---
    // A View apenas observa o estado do ViewModel
    val listaDeCartoes by viewModel.listaDeCartoes.collectAsState()

    // Estados locais da UI (para o Dialog)
    var mostrarDialog by remember { mutableStateOf(false) }
    var cartaoParaEditar by remember { mutableStateOf<Cartao?>(null) }


    // --- INTERFACE GRÁFICA (UI) ---
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Voltar")
                }
                Text("Cartões", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            }
            IconButton(onClick = {
                cartaoParaEditar = null
                mostrarDialog = true
            }) {
                Icon(Icons.Default.Add, contentDescription = "Adicionar Cartão")
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFA500)),
            shape = RoundedCornerShape(16.dp)
        ) {
            if (listaDeCartoes.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxWidth().height(150.dp).padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Nenhum cartão. Adicione um no '+'", color = Color.White)
                }
            } else {
                LazyRow(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(listaDeCartoes) { cartao ->
                        CartaoItem(
                            cartao = cartao,
                            onCartaoClicked = {
                                cartaoParaEditar = cartao
                                mostrarDialog = true
                            },
                            // A View envia eventos para o ViewModel
                            onCartaoDeleted = { viewModel.deletarCartao(cartao) }
                        )
                    }
                }
            }
        }

        Text("Serviços", fontSize = 20.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp))
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ServiceCard(title = "Segurança", icon = Icons.Outlined.Lock)
            ServiceCard(title = "Carteiras", icon = Icons.Outlined.ShoppingCart)
            ServiceCard(title = "Solicitar...", icon = Icons.Default.ThumbUp)
        }
    }

    if (mostrarDialog) {
        CartaoDialog(
            cartaoParaEditar = cartaoParaEditar,
            onDismiss = { mostrarDialog = false },
            onConfirm = { cartao ->
                // A View envia eventos para o ViewModel
                if (cartaoParaEditar == null) {
                    viewModel.inserirCartao(cartao)
                } else {
                    viewModel.atualizarCartao(cartao)
                }
                mostrarDialog = false
            }
        )
    }
}

// O item do cartão
@Composable
fun CartaoItem(cartao: Cartao, onCartaoClicked: () -> Unit, onCartaoDeleted: () -> Unit) {
    Card(
        modifier = Modifier
            .width(250.dp)
            .height(150.dp)
            .clickable { onCartaoClicked() },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            IconButton(onClick = onCartaoDeleted, modifier = Modifier.align(Alignment.TopEnd)) {
                Icon(Icons.Default.Delete, contentDescription = "Deletar", tint = Color.Red)
            }
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(cartao.nome, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Text("**** **** **** ${cartao.ultimosDigitos}", fontSize = 14.sp)
                Text(cartao.bandeira, fontSize = 12.sp, color = Color.Gray)
            }
        }
    }
}

// O Dialog de Adicionar/Editar
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartaoDialog(
    cartaoParaEditar: Cartao?,
    onDismiss: () -> Unit,
    onConfirm: (Cartao) -> Unit
) {
    var nome by remember { mutableStateOf(cartaoParaEditar?.nome ?: "") }
    var ultimosDigitos by remember { mutableStateOf(cartaoParaEditar?.ultimosDigitos ?: "") }
    var bandeira by remember { mutableStateOf(cartaoParaEditar?.bandeira ?: "") }

    Dialog(onDismissRequest = onDismiss) {
        Card(shape = RoundedCornerShape(16.dp)) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = if (cartaoParaEditar == null) "Adicionar Novo Cartão" else "Editar Cartão",
                    style = MaterialTheme.typography.titleLarge
                )

                OutlinedTextField(value = nome, onValueChange = { nome = it }, label = { Text("Apelido do Cartão") })
                OutlinedTextField(
                    value = ultimosDigitos,
                    onValueChange = { if (it.length <= 4) ultimosDigitos = it.filter { c -> c.isDigit() } },
                    label = { Text("Últimos 4 dígitos") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )
                OutlinedTextField(value = bandeira, onValueChange = { bandeira = it }, label = { Text("Bandeira (Ex: Visa)") })

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = onDismiss) { Text("Cancelar") }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(onClick = {
                        val cartaoAtualizado = cartaoParaEditar?.copy(
                            nome = nome,
                            ultimosDigitos = ultimosDigitos,
                            bandeira = bandeira
                        ) ?: Cartao(
                            nome = nome,
                            ultimosDigitos = ultimosDigitos, // Corrigido
                            bandeira = bandeira,
                            corHex = "#FFFFFF"
                        )
                        onConfirm(cartaoAtualizado)
                    }) {
                        Text("Salvar")
                    }
                }
            }
        }
    }
}

// O card de serviço
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RowScope.ServiceCard(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Card(onClick = {}, modifier = Modifier.weight(1f), colors = CardDefaults.cardColors(containerColor = Color(0xFFF0F0F0))) {
        Column(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = Color(0xFFFFA500), modifier = Modifier.size(32.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(title, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = Color.Black)
        }
    }
}