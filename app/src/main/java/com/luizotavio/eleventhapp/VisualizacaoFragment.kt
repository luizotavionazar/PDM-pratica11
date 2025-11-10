package com.luizotavio.eleventhapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.activityViewModels

class VisualizacaoFragment : Fragment() {
    private val sharedViewModel: SharedViewModel by activityViewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val visualizacao = inflater.inflate(R.layout.fragment_visualizacao, container, false)
        val campoNome = visualizacao.findViewById<TextView>(R.id.label2Nome)
        val campoDocumento = visualizacao.findViewById<TextView>(R.id.label2Documento)
        val campoTelefone = visualizacao.findViewById<TextView>(R.id.label2Telefone)
        val campoEmail = visualizacao.findViewById<TextView>(R.id.label2Email)
        val campoCep = visualizacao.findViewById<TextView>(R.id.label2Cep)

        sharedViewModel.cliente.observe(viewLifecycleOwner){
            cliente ->
            campoNome.text = "${cliente.nome}"
            campoDocumento.text = "${cliente.documento}"
            campoTelefone.text = "${cliente.telefone}"
            campoEmail.text = "${cliente.email}"
            campoCep.text = "${cliente.cep}"
        }

        return visualizacao
    }

}