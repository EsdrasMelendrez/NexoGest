package com.example.app_movil_04

import android.text.method.PasswordTransformationMethod
import android.view.View

internal object OcultarClave : PasswordTransformationMethod() {
    override fun getTransformation(source: CharSequence, view: View): CharSequence = Asteriscos(source)
}

/** Refleja altas y borrados sin mostrar siquiera la última letra. */
internal class Asteriscos(private val texto: CharSequence) : CharSequence {
    override val length get() = texto.length
    override fun get(index: Int): Char {
        require(index in 0 until length)
        return '*'
    }
    override fun subSequence(startIndex: Int, endIndex: Int): CharSequence {
        require(startIndex in 0..endIndex && endIndex <= length)
        return "*".repeat(endIndex - startIndex)
    }
    override fun toString() = "*".repeat(length)
}
