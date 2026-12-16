package com.controlador;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Controlador encargado de recibir los datos del formulario web y despachar
 * el resultado hacia la vista JSP correspondiente.
 * Evidencia: GA7-220501096-AA3-EV01
 */
@WebServlet("/procesar")
public class ProcesarServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    /**
     * Procesa las peticiones HTTP POST enviadas desde index.html.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Establece UTF-8 para conservar tildes y caracteres especiales
        request.setCharacterEncoding("UTF-8");

        // Obtiene y limpia espacios en blanco del parámetro "nombre"
        String nombreUsuario = request.getParameter("nombre");
        if (nombreUsuario != null) {
            nombreUsuario = nombreUsuario.trim();
        }

        // Genera el mensaje de respuesta para la vista de resultados
        String resultadoMensaje = "¡Bienvenido, " + nombreUsuario
                + "! Sus datos fueron procesados correctamente.";

        // Envía el atributo a resultado.jsp y redirige internamente
        request.setAttribute("resultado", resultadoMensaje);
        request.getRequestDispatcher("resultado.jsp").forward(request, response);
    }
}
