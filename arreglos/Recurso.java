package com.uce.arreglos;

public abstract class Recurso {

private String id;
private String titulo;
private boolean disponible;
 
public Recurso(String id, String titulo, boolean disponible){
    this.id = id;
    this.titulo = titulo;
    this.disponible = disponible;
}
 
public abstract void mostrarFichaTecnica();

public void getInfo(){
    System.out.println("ID: " + id);
    System.out.println("Titulo: " + titulo);
    System.out.println("Disponible: " + (disponible ? "si" : "no"));
}

public static void Imprimir() {
    
}
}
