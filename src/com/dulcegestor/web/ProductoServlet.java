package com.dulcegestor.web;

import com.dulcegestor.dao.ProductoDAO;
import com.dulcegestor.modelo.Producto;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/productos")
public class ProductoServlet extends HttpServlet {

    private final ProductoDAO productoDAO = new ProductoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "listar";
        }

        switch (accion) {
            case "nuevo":
                request.setAttribute("modo", "crear");
                RequestDispatcher rdNuevo = request.getRequestDispatcher("/formulario_producto.jsp");
                rdNuevo.forward(request, response);
                break;

            case "editar":
                int idEditar = Integer.parseInt(request.getParameter("id"));
                Producto productoEditar = buscarPorId(idEditar);
                request.setAttribute("producto", productoEditar);
                request.setAttribute("modo", "actualizar");
                RequestDispatcher rdEditar = request.getRequestDispatcher("/formulario_producto.jsp");
                rdEditar.forward(request, response);
                break;

            case "eliminar":
                int idEliminar = Integer.parseInt(request.getParameter("id"));
                productoDAO.eliminar(idEliminar);
                response.sendRedirect(request.getContextPath() + "/productos");
                break;

            default:
                List<Producto> lista = productoDAO.consultar();
                request.setAttribute("productos", lista);
                RequestDispatcher rdLista = request.getRequestDispatcher("/productos.jsp");
                rdLista.forward(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String accion = request.getParameter("accion");
        String nombre = request.getParameter("nombre");
        double precio = Double.parseDouble(request.getParameter("precio"));
        int stock = Integer.parseInt(request.getParameter("stock"));

        if ("actualizar".equals(accion)) {
            int id = Integer.parseInt(request.getParameter("id"));
            productoDAO.actualizarStock(id, stock);
        } else {
            Producto nuevo = new Producto();
            nuevo.setNombre(nombre);
            nuevo.setPrecio(precio);
            nuevo.setStock(stock);
            productoDAO.insertar(nuevo);
        }

        response.sendRedirect(request.getContextPath() + "/productos");
    }

    private Producto buscarPorId(int id) {
        List<Producto> lista = productoDAO.consultar();
        for (Producto p : lista) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }
}