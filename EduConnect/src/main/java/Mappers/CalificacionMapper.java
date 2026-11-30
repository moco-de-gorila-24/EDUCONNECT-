/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import Entidades.Calificacion;
import org.bson.Document;

/**
 *
 * @author Jorge
 */
public class CalificacionMapper {

    /**
     * Convierte una calificación en un documento BSON.
     */
    public static Document toDocument(Calificacion calificacion) {
        return new Document("_id", calificacion.getId()).append("entregaId", calificacion.getEntregaId()).append("actividadId", calificacion.getActividadId()).append("correoEstudiante", calificacion.getCorreoEstudiante()).append("calificacion", calificacion.getCalificacion()).append("observaciones", calificacion.getObservaciones()).append("fechaCalificacion", calificacion.getFechaCalificacion()).append("activo", calificacion.isActivo());
    }

    /**
     * Convierte un documento BSON en una entidad Calificacion.
     */
    public static Calificacion toEntity(Document documento) {
        return new Calificacion(documento.getString("_id"), documento.getString("entregaId"), documento.getString("actividadId"), documento.getString("correoEstudiante"), documento.getDouble("calificacion"), documento.getString("observaciones"), documento.getDate("fechaCalificacion"), documento.getBoolean("activo", true));
    }  
}