
package com.example.ListaDeLaCompra;

public class Item {

    private String nombre;
    private int cantidad;
    private int imagenRes;

    public Item(String nombre, int cantidad, int imagenRes) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.imagenRes = imagenRes;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getImagenRes() {
        return imagenRes;
    }
}
