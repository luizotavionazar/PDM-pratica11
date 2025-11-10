package com.luizotavio.eleventhapp

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class VisualizarPagina (activity: FragmentActivity) : FragmentStateAdapter(activity) {
    override fun getItemCount(): Int = 2
    override fun createFragment(posicao: Int): Fragment {
        return when (posicao) {
            0 -> CadastroFragment()
            1 -> VisualizacaoFragment()
            else -> throw IllegalStateException("Opção inválida!\nPosição: $posicao")
        }
    }
}