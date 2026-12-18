<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" language="java" import="java.util.List, com.dulcegestor.modelo.Producto" %>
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
                <th>Categoría</th>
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
                <td><%= p.getIdProducto() %></td>
                <td><%= p.getNombre() %></td>
                <td><%= p.getPrecio() %></td>
                <td><%= p.getStock() %></td>
                <td><%= p.getCategoriaId() %></td>
                <td>
                    <a href="<%= request.getContextPath() %>/productos?accion=editar&id=<%= p.getIdProducto() %>">Editar</a>
                    |
                    <a href="<%= request.getContextPath() %>/productos?accion=eliminar&id=<%= p.getIdProducto() %>"
                       onclick="return confirm('¿Seguro que deseas eliminar este producto?');">Eliminar</a>
                </td>
            </tr>
            <%
                    }
                } else {
            %>
            <tr>
                <td colspan="6">No hay productos registrados.</td>
            </tr>
            <%
                }
            %>
        </tbody>
    </table>
</body>
</html>