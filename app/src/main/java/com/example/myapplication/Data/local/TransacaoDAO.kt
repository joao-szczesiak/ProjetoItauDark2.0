package com.example.myapplication.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface TransacaoDao {
    @Insert suspend fun inserirTransacao(transacao: Transacao)
    @Update suspend fun atualizarTransacao(transacao: Transacao)
    @Delete suspend fun deletarTransacao(transacao: Transacao)
    @Query("SELECT * FROM tabela_de_transacoes ORDER BY id DESC")
    fun buscarTodasAsTransacoes(): Flow<List<Transacao>>
}