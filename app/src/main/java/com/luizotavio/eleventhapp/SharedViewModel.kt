package com.luizotavio.eleventhapp

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

data class Cliente (
    val nome: String,
    val documento: String,
    val telefone: String,
    val email: String,
    val cep: String,
)

class SharedViewModel: ViewModel() {
    private val _cliente = MutableLiveData<Cliente>()
    val cliente: LiveData<Cliente> = _cliente

    fun setCliente(nome: String, documento: String, telefone: String, email: String, cep: String){
        _cliente.value = Cliente(nome, documento, telefone, email, cep)
    }
}