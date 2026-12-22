package com.example.saboresdemitierra.modelo

//Representa un plato solicitado por la mesa
class ItemMesa (
    val itemMenu: ItemMenu,
            var cantidad: Int = 0

){
    //Calcula el subtotal según la cantidad solicitada
    fun calcularSubtotal():Int{
        return itemMenu.precio * cantidad
    }
}