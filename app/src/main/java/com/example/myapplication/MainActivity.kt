package com.example.myapplication
import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Send
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.graphics.toColorInt
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.ui.cartoes.CartoesScreen
import com.example.myapplication.ui.extrato.ExtratoScreen
import com.example.myapplication.ui.login.TelaLoginScreen
import com.example.myapplication.ui.notificacoes.NotificationsScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
              AppNavigation()
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "TelaLogin") {
        composable("TelaGeral") {TelaGeral(navController) }
        composable("TelaLogin") { TelaLoginScreen(navController) }
        composable("NotificationsScreen") { NotificationsScreen(navController) }
        composable("ExtratoScreen") { ExtratoScreen(navController) }
        composable("CartoesScreen") { CartoesScreen(navController) }
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaGeral(navController: NavHostController){
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color(0xFFE0F7FA)
    ){
        Column(
            verticalArrangement = Arrangement.spacedBy(15.dp),
            modifier = Modifier.padding(horizontal = 20.dp)
        ) {
            Header()
            CardLinha1()
            CardLinha2()
            CardLinha3(navController)
            CardLinha4(navController)
        }
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun Header(){
    Surface(
        color = Color.Transparent,
        modifier = Modifier.padding(top = 30.dp, bottom = 15.dp)
    ){
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(
                Icons.Filled.AccountCircle, "Icone de Usuario",
                modifier = Modifier.size(40.dp)
            )

            Column {
                Text(
                    style = MaterialTheme.typography.titleLarge,
                    text = "Olá, Oswaldo"
                )

                Text(
                    style = MaterialTheme.typography.titleMedium,
                    text = "CPF ***.546.***-32"
                )
            }
            Box(
                contentAlignment = Alignment.BottomEnd,
                modifier = Modifier.fillMaxWidth()
            ){
                OutlinedButton(
                    onClick = { /*TODO*/ },
                    modifier = Modifier
                        .width(125.dp)
                        .height(35.dp)
                        .padding(end = 16.dp),
                    border = BorderStroke(1.dp, Color("#4B0082".toColorInt())),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(2.dp)

                ) {
                    Text(
                        text = "Trocar conta",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color("#4B0082".toColorInt())
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
fun CardLinha1() {
    Surface(
        color = Color.Transparent
    ) {
        Card(
            onClick = { /*TODO*/ },
            colors = CardDefaults.cardColors(Color.White),
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
        ) {
            Box(
                modifier = Modifier.fillMaxSize()
            ) {
                Icon(
                    Icons.Outlined.Lock,
                    "Cadeado",
                    tint = Color(0xFFFFA500),
                    modifier = Modifier
                        .size(60.dp)
                        .padding(top = 20.dp, start = 15.dp)
                )
                Text(
                    text = "Acessar",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(bottom = 20.dp, start = 15.dp)
                )
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
fun CardLinha2() {
    Surface(
        color = Color.Transparent
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(15.dp)
        ) {
            Card(
                onClick = { /*TODO*/ },
                colors = CardDefaults.cardColors(Color.White),
                modifier = Modifier
                    .weight(1f)
                    .height(150.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize()
                ) {
                    Icon(
                        Icons.Default.ArrowForward,
                        "Seta pra Direita",
                        tint = Color(0xFFFFA500),
                        modifier = Modifier
                            .size(60.dp)
                            .padding(top = 20.dp, start = 15.dp)
                    )
                    Text(
                        text = "Pix e transferir",
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(bottom = 20.dp, start = 15.dp)
                    )
                }
            }
            Card(
                onClick = { /*TODO*/ },
                colors = CardDefaults.cardColors(Color.White),
                modifier = Modifier
                    .weight(1f)
                    .height(150.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize()
                ) {
                    Icon(
                        Icons.Outlined.Send,
                        "Enviar",
                        tint = Color(0xFFFFA500),
                        modifier = Modifier
                            .size(60.dp)
                            .padding(top = 20.dp, start = 15.dp)
                    )
                    Text(
                        text = "Pagar",
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(bottom = 20.dp, start = 15.dp)
                    )
                }
            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CardLinha3(navController:NavHostController) {
    Surface(
        color = Color.Transparent
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(15.dp)
        ) {
            Card(
                onClick = { navController.navigate("ExtratoScreen") },
                colors = CardDefaults.cardColors(Color.White),
                modifier = Modifier
                    .weight(1f)
                    .height(150.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize()
                ) {
                    Icon(
                        Icons.Default.List,
                        "Lista",
                        tint = Color(0xFFFFA500),
                        modifier = Modifier
                            .size(60.dp)
                            .padding(top = 20.dp, start = 15.dp)
                    )
                    Text(
                        text = "Extrato",
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(bottom = 20.dp, start = 15.dp)
                    )
                }
            }
            Card(
                onClick = { navController.navigate("CartoesScreen") },
                colors = CardDefaults.cardColors(Color.White),
                modifier = Modifier
                    .weight(1f)
                    .height(150.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize()
                ) {
                    Icon(
                        Icons.Outlined.ShoppingCart,
                        "Carrinho de Compras",
                        tint = Color(0xFFFFA500),
                        modifier = Modifier
                            .size(60.dp)
                            .padding(top = 20.dp, start = 15.dp)
                    )
                    Text(
                        text = "Cartões",
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(bottom = 20.dp, start = 15.dp)
                    )
                }
            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CardLinha4(navController: NavHostController) {
    Surface(
        color = Color.Transparent
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(15.dp)
        ) {
            Card(
                onClick = { /*TODO*/ },
                colors = CardDefaults.cardColors(Color.White),
                modifier = Modifier
                    .weight(1f)
                    .height(125.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize()
                ) {
                    Icon(
                        Icons.Outlined.Send,
                        "Enviar",
                        tint = Color(0xFFFFA500),
                        modifier = Modifier
                            .size(50.dp)
                            .padding(top = 20.dp, start = 15.dp)
                    )
                    Text(
                        text = "Área pix",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(bottom = 20.dp, start = 15.dp)
                    )
                }
            }
            Card(
                onClick = { /*TODO*/ },
                colors = CardDefaults.cardColors(Color.White),
                modifier = Modifier
                    .weight(1f)
                    .height(125.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize()
                ) {
                    Icon(
                        Icons.Outlined.Info,
                        "Info",
                        tint = Color(0xFFFFA500),
                        modifier = Modifier
                            .size(50.dp)
                            .padding(top = 20.dp, start = 15.dp)
                    )
                    Text(
                        text = "iToken",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(bottom = 20.dp, start = 15.dp)
                    )
                }
            }
            Card(
                onClick = { navController.navigate("NotificationsScreen") },
                colors = CardDefaults.cardColors(Color.White),
                modifier = Modifier
                    .weight(1f)
                    .height(125.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize()
                ) {
                    Icon(
                        Icons.Outlined.Email,
                        "Caixa de Email",
                        tint = Color(0xFFFFA500),
                        modifier = Modifier
                            .size(50.dp)
                            .padding(top = 20.dp, start = 15.dp)
                    )
                    Text(
                        text = "Notificações",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(bottom = 20.dp, start = 15.dp)
                    )
                }
            }
        }
    }
}