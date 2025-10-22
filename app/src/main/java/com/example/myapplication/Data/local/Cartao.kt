package com.example.myapplication.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tabela_de_cartoes")
data class Cartao(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nome: String,
    val ultimosDigitos: String,
    val bandeira: String,
    val corHex: String
)