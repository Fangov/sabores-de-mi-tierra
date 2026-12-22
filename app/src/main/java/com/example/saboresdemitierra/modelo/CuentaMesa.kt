package com.example.saboresdemitierra.modelo

// Administra los pedidos y los montos de la mesa.
class CuentaMesa(val mesa: Int) {

    private val items = mutableListOf<ItemMesa>()
    var aceptaPropina: Boolean = true

    // Agrega un plato a la cuenta.
    fun agregarItem(itemMenu: ItemMenu, cantidad: Int) {
        agregarItem(ItemMesa(itemMenu, cantidad))
    }

    fun agregarItem(itemMesa: ItemMesa) {
        items.add(itemMesa)
    }

    // Calcula el total de los platos solicitados.
    fun calcularTotalSinPropina(): Int {
        return items.sumOf { it.calcularSubtotal() }
    }

    // Calcula la propina opcional del 10%.
    fun calcularPropina(): Int {
        return if (aceptaPropina) {
            calcularTotalSinPropina() / 10
        } else {
            0
        }
    }

    // Calcula el monto final a pagar.
    fun calcularTotalConPropina(): Int {
        return calcularTotalSinPropina() + calcularPropina()
    }
}