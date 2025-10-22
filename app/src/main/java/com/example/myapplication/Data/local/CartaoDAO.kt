package com.example.myapplication.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface CartaoDao {
    @Insert suspend fun inserirCartao(cartao: Cartao)
    @Update suspend fun atualizarCartao(cartao: Cartao)
    @Delete suspend fun deletarCartao(cartao: Cartao)
    @Query("SELECT * FROM tabela_de_cartoes ORDER BY id DESC")
    fun buscarTodosOsCartoes(): Flow<List<Cartao>>
}