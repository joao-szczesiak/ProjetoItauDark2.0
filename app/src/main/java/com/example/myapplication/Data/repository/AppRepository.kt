package com.example.myapplication.data.repository

import android.app.Application
import com.example.myapplication.data.local.AppDatabase
import com.example.myapplication.data.local.Cartao
import com.example.myapplication.data.local.Transacao
import kotlinx.coroutines.flow.Flow

// O Repositório é a única fonte de verdade para os ViewModels.
class AppRepository(application: Application) {

    // O Repositório acessa os DAOs
    private val cartaoDao = AppDatabase.getDatabase(application).cartaoDao()
    private val transacaoDao = AppDatabase.getDatabase(application).transacaoDao()

    // --- API para Cartões ---
    fun buscarTodosOsCartoes(): Flow<List<Cartao>> = cartaoDao.buscarTodosOsCartoes()
    suspend fun inserirCartao(cartao: Cartao) = cartaoDao.inserirCartao(cartao)
    suspend fun atualizarCartao(cartao: Cartao) = cartaoDao.atualizarCartao(cartao)
    suspend fun deletarCartao(cartao: Cartao) = cartaoDao.deletarCartao(cartao)

    // --- API para Transações ---
    fun buscarTodasAsTransacoes(): Flow<List<Transacao>> = transacaoDao.buscarTodasAsTransacoes()
    suspend fun inserirTransacao(transacao: Transacao) = transacaoDao.inserirTransacao(transacao)
    suspend fun atualizarTransacao(transacao: Transacao) = transacaoDao.atualizarTransacao(transacao)
    suspend fun deletarTransacao(transacao: Transacao) = transacaoDao.deletarTransacao(transacao)
}