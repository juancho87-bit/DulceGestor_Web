package com.dulcegestor.modelo;

public class Producto {
    public int idProducto;
    public String nombre;
    public double precio;
    public int stock;
    public int categoriaId;

    public int getIdProducto() { return idProducto; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }
    public int getCategoriaId() { return categoriaId; }
}