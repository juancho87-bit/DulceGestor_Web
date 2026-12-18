<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.dulcegestor.modelo.Producto" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>DulceGestor - Inventario de Productos</title>
</head>
<body>
    <h1>Inventario de Productos - DulceGestor</h1>

    <p>
        <a href="<%= request.getContextPath() %>/productos?accion=nuevo">Nuevo producto</a>
    </p>

    <table border="1" cellpadding="6" cellspacing="0">
        <thead>
            <tr>
                <th>ID</th>
                <th>Nombre</th>
                <th>Precio</th>
                <th>Stock</th>
                <th>Acciones</th>
            </tr>
        </thead>
        <tbody>
            <%
                List<Producto> productos = (List<Producto>) request.getAttribute("productos");
                if (productos != null && !productos.isEmpty()) {
                    for (Producto p : productos) {
            %>
            <tr>
                <td><%= p.getId() %></td>
                <td><%= p.getNombre() %></td>
                <td><%= p.getPrecio() %></td>
                <td><%= p.getStock() %></td>
                <td>
                    <a href="<%= request.getContextPath() %>/productos?accion=editar&id=<%= p.getId() %>">Editar</a>
                    |
                    <a href="<%= request.getContextPath() %>/productos?accion=eliminar&id=<%= p.getId() %>"
                       onclick="return confirm('¿Seguro que deseas eliminar este producto?');">Eliminar</a>
                </td>
            </tr>
            <%
                    }
                } else {
            %>
            <tr>
                <td colspan="5">No hay productos registrados.</td>
            </tr>
            <%
                }
            %>
        </tbody>
    </table>
</body>
</html>