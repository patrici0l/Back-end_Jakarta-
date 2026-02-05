package com.lucero.web.api;

import com.lucero.web.dao.NotificacionDAO;
import com.lucero.web.model.Notificacion;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;

@Path("/whatsapp")
public class WhatsAppResource {

    @Inject
    private NotificacionDAO dao;

    @GET
    @Path("/link")
    @Produces(MediaType.APPLICATION_JSON) // Asegura que la respuesta sea un JSON válido
    public Response crearLink(
            @QueryParam("telefono") String telefono, 
            @QueryParam("mensaje") String mensaje) {
        
        // 1. Validación de parámetros
        if (telefono == null || mensaje == null || telefono.isBlank() || mensaje.isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST)
                           .entity(Map.of("error", "Faltan parámetros: telefono o mensaje"))
                           .build();
        }

        // 2. Limpieza del teléfono (solo números) y codificación del mensaje
        String num = telefono.replaceAll("[^0-9]", "");
        String url = "https://wa.me/" + num + "?text=" + URLEncoder.encode(mensaje, StandardCharsets.UTF_8);

        try {
            // 3. Persistencia en la base de datos
            Notificacion n = new Notificacion();
            n.setDestino(num);
            n.setMensaje(mensaje);
            n.setLink(url);
            dao.insertar(n);

            // 4. Respuesta exitosa
            return Response.ok(Map.of("link", url)).build();
            
        } catch (Exception e) {
            // Manejo de error por si falla la base de datos
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                           .entity(Map.of("error", "Error al guardar en BD: " + e.getMessage()))
                           .build();
        }
    }
}