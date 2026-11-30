/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import DTO.CalificacionDTO;
import Entidades.Calificacion;
import org.bson.Document;

/**
 *
 * @author Jorge
 */
public class CalificacionMapper {

    public static CalificacionDTO toDTO(Calificacion calificacion) {
        if (calificacion == null) return null;
        return new CalificacionDTO(calificacion.getId(), calificacion.getEntregaId(), calificacion.getActividadId(), calificacion.getCorreoEstudiante(), calificacion.getCalificacion(), calificacion.getObservaciones(), calificacion.getFechaCalificacion(), calificacion.isActivo());
    }

    public static Calificacion toEntity(CalificacionDTO dto) {
        if (dto == null) return null;
        return new Calificacion(dto.getId(), dto.getEntregaId(), dto.getActividadId(), dto.getCorreoEstudiante(), dto.getCalificacion(), dto.getObservaciones(), dto.getFechaCalificacion(), dto.isActivo());
    }

    public static Document toDocument(CalificacionDTO dto) {
        return new Document("_id", dto.getId()).append("entregaId", dto.getEntregaId()).append("actividadId", dto.getActividadId()).append("correoEstudiante", dto.getCorreoEstudiante()).append("calificacion", dto.getCalificacion()).append("observaciones", dto.getObservaciones()).append("fechaCalificacion", dto.getFechaCalificacion()).append("activo", dto.isActivo());
    }

    public static CalificacionDTO toDTO(Document documento) {
        return new CalificacionDTO(documento.getString("_id"), documento.getString("entregaId"), documento.getString("actividadId"), documento.getString("correoEstudiante"), documento.getDouble("calificacion"), documento.getString("observaciones"), documento.getDate("fechaCalificacion"), documento.getBoolean("activo", true));
    }

    public static Document toDocument(Calificacion calificacion) {
        return toDocument(toDTO(calificacion));
    }

    /**
     * Convierte un documento BSON en una entidad Calificacion.
     */
    public static Calificacion toEntity(Document documento) {
        return toEntity(toDTO(documento));
    }
}