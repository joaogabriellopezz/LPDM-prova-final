package com.example.listadecompras

import org.junit.Assert.assertEquals
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun listaVazia() {
        assertEquals("Sua lista está vazia", mensagemDoContador(0))
    }

    @Test
    fun listaComUmItem() {
        assertEquals("1 item na lista", mensagemDoContador(1))
    }

    @Test
    fun listaComVariosItens() {
        assertEquals("3 itens na lista", mensagemDoContador(3))
    }

}
