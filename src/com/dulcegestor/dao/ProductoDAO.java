package com.dulcegestor.dao;

import com.dulcegestor.conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ProductoDAO {

    public void insertar(String nombre, double precio, int stock, int id_categoria) throws Exception {
        Connection con = ConexionBD.conectar();
        String sql = "INSERT INTO PRODUCTO (nombre, precio, stock, id_categoria) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, nombre);
        ps.setDouble(2, precio);
        ps.setInt(3, stock);
        ps.setInt(4, id_categoria);
        ps.executeUpdate();
        con.close();
    }

    public void consultar() throws Exception {
        Connection con = ConexionBD.conectar();
        String sql = "SELECT * FROM PRODUCTO";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            System.out.println(
                rs.getInt("id_producto") + " - " +
                rs.getString("nombre") + " - $" +
                rs.getDouble("precio") + " - stock: " +
                rs.getInt("stock")
            );
        }
        con.close();
    }
    
public java.util.List<com.dulcegestor.modelo.Producto> listarProductos() throws Exception {
        java.util.List<com.dulcegestor.modelo.Producto> lista = new java.util.ArrayList<>();
        Connection con = ConexionBD.conectar();
        String sql = "SELECT id_producto, nombre, precio, stock, id_categoria FROM PRODUCTO";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            com.dulcegestor.modelo.Producto p = new com.dulcegestor.modelo.Producto();
            p.idProducto = rs.getInt("id_producto");
            p.nombre = rs.getString("nombre");
            p.precio = rs.getDouble("precio");
            p.stock = rs.getInt("stock");
            p.categoriaId = rs.getInt("id_categoria");
            lista.add(p);
        }
        con.close();
        return lista;
    }


    public void actualizarStock(int idProducto, int nuevoStock) throws Exception {
        Connection con = ConexionBD.conectar();
        String sql = "UPDATE PRODUCTO SET stock = ? WHERE id_producto = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, nuevoStock);
        ps.setInt(2, idProducto);
        ps.executeUpdate();
        con.close();
    }

    public void eliminar(int idProducto) throws Exception {
        Connection con = ConexionBD.conectar();
        String sql = "DELETE FROM PRODUCTO WHERE id_producto = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, idProducto);
        ps.executeUpdate();
        con.close();
    }
}