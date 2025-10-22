package com.example.myapplication.ui.extrato

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.local.Transacao
import com.example.myapplication.data.repository.AppRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ExtratoViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = AppRepository(application)

    val listaDeTransacoes: StateFlow<List<Transacao>> = repository.buscarTodasAsTransacoes()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = emptyList()
        )

    fun inserirTransacao(transacao: Transacao) {
        viewModelScope.launch { repository.inserirTransacao(transacao) }
    }
    fun atualizarTransacao(transacao: Transacao) {
        viewModelScope.launch { repository.atualizarTransacao(transacao) }
    }
    fun deletarTransacao(transacao: Transacao) {
        viewModelScope.launch { repository.deletarTransacao(transacao) }
    }
}