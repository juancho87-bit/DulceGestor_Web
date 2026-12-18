<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.dulcegestor.modelo.Producto" %>
<%
    String modo = (String) request.getAttribute("modo");
    if (modo == null) {
        modo = "crear";
    }
    Producto producto = (Producto) request.getAttribute("producto");
    boolean editando = "actualizar".equals(modo) && producto != null;
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title><%= editando ? "Editar Producto" : "Nuevo Producto" %> - DulceGestor</title>
</head>
<body>
    <h1><%= editando ? "Editar Stock del Producto" : "Registrar Nuevo Producto" %></h1>

    <form method="post" action="<%= request.getContextPath() %>/productos">
        <input type="hidden" name="accion" value="<%= editando ? "actualizar" : "crear" %>">
        <% if (editando) { %>
            <input type="hidden" name="id" value="<%= producto.idProducto %>">
        <% } %>

        <p>
            <label for="nombre">Nombre:</label><br>
            <input type="text" id="nombre" name="nombre" required
                   value="<%= editando ? producto.nombre : "" %>">
        </p>

        <p>
            <label for="categoriaId">ID Categoría:</label><br>
            <input type="number" id="categoriaId" name="categoriaId" required
                   value="<%= editando ? producto.categoriaId : "1" %>">
        </p>

        <p>
            <label for="precio">Precio:</label><br>
            <input type="number" step="0.01" id="precio" name="precio" required
                   value="<%= editando ? producto.precio : "" %>">
        </p>

        <p>
            <label for="stock">Stock:</label><br>
            <input type="number" id="stock" name="stock" required
                   value="<%= editando ? producto.stock : "" %>">
        </p>

        <p>
            <button type="submit"><%= editando ? "Actualizar" : "Guardar" %></button>
            <a href="<%= request.getContextPath() %>/productos">Cancelar</a>
        </p>
    </form>
</body>
</html>