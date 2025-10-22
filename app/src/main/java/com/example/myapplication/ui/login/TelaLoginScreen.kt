package com.example.myapplication.ui.login

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

// Objeto de validação simples
object ValidadorLogin {
    fun validarCredenciais(nome: String, senha: String): Boolean {
        return nome == "Oswaldo" && senha == "123"
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaLoginScreen(navController: NavController) { // Renomeado para TelaLoginScreen

    val contexto = LocalContext.current

    var nome by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Entrar na Conta", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = nome,
            onValueChange = { nome = it },
            label = { Text("Nome de Usuário") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = senha,
            onValueChange = { senha = it },
            label = { Text("Senha") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                val loginBemSucedido = ValidadorLogin.validarCredenciais(nome, senha)
                if (loginBemSucedido) {
                    navController.navigate("TelaGeral") {
                        // Corrigido para o nome da rota correto
                        popUpTo("TelaLogin") { inclusive = true }
                    }
                    Toast.makeText(contexto, "Login Realizado com Sucesso", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(contexto, "Usuário ou senha incorretos", Toast.LENGTH_SHORT).show()
                }
            },
            colors = ButtonDefaults.buttonColors(Color(0xFFFFA500)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Entrar")
        }
    }
}