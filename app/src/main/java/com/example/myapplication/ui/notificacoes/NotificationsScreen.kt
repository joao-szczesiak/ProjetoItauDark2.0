package com.example.myapplication.ui.notificacoes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

data class PixNotification(
    val amount: String,
    val recipient: String,
    val identifier: String,
    val date: String
)

@Composable
fun NotificationsScreen(navController: NavHostController) {
    val pixNotifications = listOf(
        PixNotification("R$ 15,00", "UBER", "CNPJ 11.111.111/1111-11", "19 de agosto"),
        PixNotification("R$ 10,00", "BANCO DO BRASIL", "CNPJ 00.000.000/0000-00", "16 de agosto"),
        PixNotification("R$ 16", "FABIANO", "CPF XXX.XXX.000-XX", "15 de agosto")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Voltar")
            }
            Spacer(modifier = Modifier.weight(1f))
            IconButton(onClick = { /* Handle check */ }) {
                Icon(Icons.Default.CheckCircle, contentDescription = "Marcar como lido")
            }
            IconButton(onClick = { /* Handle settings */ }) {
                Icon(Icons.Default.Settings, contentDescription = "Configurações")
            }
        }
        Text(
            text = "Notificações",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )
        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(16.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF0F0F0))
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier.size(40.dp).clip(CircleShape).background(Color.White),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.ThumbUp, contentDescription = null, tint = Color(0xFF5A5A5A))
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Queremos saber sua opinião", fontWeight = FontWeight.SemiBold, color = Color.Black)
                            Text("O que você achou dessa versão de notificações?", color = Color.Gray)
                        }
                        IconButton(onClick = { }) {
                            Icon(Icons.Default.Close, contentDescription = "Fechar")
                        }
                    }
                }
            }
            item {
                Text(
                    text = "Mensagens novas",
                    fontSize = 12.sp,
                    color = Color.Gray,
                    modifier = Modifier
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .background(Color(0xFFE0E0E0), shape = RoundedCornerShape(8.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
            items(pixNotifications) { notification ->
                PixNotificationItem(notification)
            }
        }
    }
}

@Composable
fun PixNotificationItem(notification: PixNotification) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
    ) {
        Text("Feito. Pix enviado", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
        Spacer(modifier = Modifier.height(4.dp))
        Text("Você enviou ${notification.amount} para ${notification.recipient}", fontSize = 14.sp, color = Color.Black)
        Text(notification.identifier, fontSize = 14.sp, color = Color.Gray)
        Spacer(modifier = Modifier.height(4.dp))
        Text(notification.date, fontSize = 12.sp, color = Color.Gray)
    }
    Divider(color = Color.LightGray, thickness = 0.5.dp, modifier = Modifier.padding(top = 8.dp))
}