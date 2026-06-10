package com.uce.anidado;

import com.uce.anidado.carrito.Item;

public class Main {
    
    public static void main(String[] args) {
        carrito carrito = new carrito();

        Item item1 = carrito.new Item("Laptop", 999.99, 1);
        item1.getDetalles();
    }
}
