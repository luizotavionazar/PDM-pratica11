package com.luizotavio.eleventhapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.activityViewModels

class CadastroFragment : Fragment() {

    private val sharedViewModel: SharedViewModel by activityViewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val visualizacao = inflater.inflate(R.layout.fragment_cadastro, container, false)
        val nome = visualizacao.findViewById<EditText>(R.id.campoNome)
        val documento = visualizacao.findViewById<EditText>(R.id.campoDocumento)
        val telefone = visualizacao.findViewById<EditText>(R.id.campoTelefone)
        val email = visualizacao.findViewById<EditText>(R.id.campoEmail)
        val cep = visualizacao.findViewById<EditText>(R.id.campoTelefone)
        val botao = visualizacao.findViewById<Button>(R.id.botaoCadastro)
        botao.setOnClickListener {
            sharedViewModel.setCliente(
                nome.text.toString(),
                documento.text.toString(),
                telefone.text.toString(),
                email.text.toString(),
                cep.text.toString()
            )
        }
        return visualizacao
    }
}