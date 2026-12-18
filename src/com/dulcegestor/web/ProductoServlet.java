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

        try {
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
                    List<Producto> lista = productoDAO.listarProductos();
                    request.setAttribute("productos", lista);
                    RequestDispatcher rdLista = request.getRequestDispatcher("/productos.jsp");
                    rdLista.forward(request, response);
                    break;
            }
        } catch (Exception e) {
            throw new ServletException("Error en GET de ProductoServlet", e);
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
        int categoriaId = Integer.parseInt(request.getParameter("categoriaId"));

        try {
            if ("actualizar".equals(accion)) {
                int id = Integer.parseInt(request.getParameter("id"));
                productoDAO.actualizarStock(id, stock);
            } else {
                productoDAO.insertar(nombre, precio, stock, categoriaId);
            }
            response.sendRedirect(request.getContextPath() + "/productos");
        } catch (Exception e) {
            throw new ServletException("Error en POST de ProductoServlet", e);
        }
    }

    private Producto buscarPorId(int id) throws Exception {
        List<Producto> lista = productoDAO.listarProductos();
        for (Producto p : lista) {
            if (p.idProducto == id) {
                return p;
            }
        }
        return null;
    }
}