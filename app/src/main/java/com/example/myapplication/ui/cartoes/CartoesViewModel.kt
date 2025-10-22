package com.example.myapplication.ui.cartoes

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.local.Cartao
import com.example.myapplication.data.repository.AppRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CartoesViewModel(application: Application) : AndroidViewModel(application) {

    // O ViewModel só fala com o Repositório
    private val repository = AppRepository(application)

    val listaDeCartoes: StateFlow<List<Cartao>> = repository.buscarTodosOsCartoes()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = emptyList()
        )

    fun inserirCartao(cartao: Cartao) {
        viewModelScope.launch { repository.inserirCartao(cartao) }
    }
    fun atualizarCartao(cartao: Cartao) {
        viewModelScope.launch { repository.atualizarCartao(cartao) }
    }
    fun deletarCartao(cartao: Cartao) {
        viewModelScope.launch { repository.deletarCartao(cartao) }
    }
}