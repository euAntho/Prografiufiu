package com.uce.arreglos;

import lombok.Getter;

public class Revista extends Recurso {
    @Getter
    private String periodicidad;
     
    public Revista (String id, String titulo, boolean disponible, String periodicidad){
    super(id,titulo, disponible);
    this.periodicidad = periodicidad;
 
}
 
@Override
public void mostrarFichaTecnica(){
     System.out.println(" Periodicidad: " + periodicidad);
}
}
