package com.uce.anidado;

import lombok.Getter;
import lombok.Setter;

public class carrito {
    
    public String Id;
    public String getInfo() {
        return "obteniendo informacion...";
    }
    public String getInstanceId() {
        return "obteniendo id de instancia...";
    }

    class Item {
        private String nombre;
        private double precio;
        @Getter
        @Setter
        private int cantidad;
        @Getter
        @Setter
        private String detalles;

        public Item(String nombre, double precio, int cantidad) {
            this.nombre = nombre;
            this.precio = precio;
            this.cantidad = cantidad;
        }

        public String getNombre() {
            return nombre;
        }

        public double getPrecio() {
            return precio;
        }

        public String getId() {
            return Id;
        }

        public String getInstanceId() {
            return carrito.this.getInstanceId();
        }
    }
}
