package com.dulcegestor.app;

import com.dulcegestor.dao.ProductoDAO;

public class Main {
    public static void main(String[] args) {
        ProductoDAO dao = new ProductoDAO();

        try {
            System.out.println("=== 1. CONSULTAR INICIAL ===");
            dao.consultar();

            System.out.println("=== 2. INSERTAR PRODUCTO DE PRUEBA ===");
            dao.insertar("Galleta prueba", 1500.0, 20, 1);
            dao.consultar();

            System.out.println("=== 3. ACTUALIZAR STOCK (ID 1 - Pan de bono) ===");
            dao.actualizarStock(1, 30);
            dao.consultar();

            System.out.println("=== 4. ELIMINAR PRODUCTO DE PRUEBA (ID 2) ===");
            dao.eliminar(2);
            dao.consultar();

            dao.insertar("Pan blandito", 1200.0, 50, 1);
            dao.insertar("Croasan", 3200.0, 25, 1);
            dao.consultar();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}