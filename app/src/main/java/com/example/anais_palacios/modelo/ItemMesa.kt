package com.example.anais_palacios.modelo

class ItemMesa(
    val itemMenu: ItemMenu,
    val cantidad: Int
) {
    fun calcularSubtotal(): Int {
        val precioUnitario = itemMenu.precio.toIntOrNull() ?: 0
        return precioUnitario * cantidad
    }
}