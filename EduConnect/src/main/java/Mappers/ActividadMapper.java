/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import DTO.ActividadDTO;
import Entidades.Actividad;
import org.bson.Document;

/**
 *
 * @author Jorge
 */
public class ActividadMapper {

    public static ActividadDTO toDTO(Actividad actividad) {
        if (actividad == null) return null;
        return new ActividadDTO(actividad.getId(), actividad.getIdCurso(), actividad.getTitulo(), actividad.getDescripcion(), actividad.getFechaPublicacion(), actividad.getFechaLimite(), actividad.getPuntuacionMaxima(), actividad.isActivo());
    }

    public static Actividad toEntity(ActividadDTO dto) {
        if (dto == null) return null;
        return new Actividad(dto.getId(), dto.getIdCurso(), dto.getTitulo(), dto.getDescripcion(), dto.getFechaPublicacion(), dto.getFechaLimite(), dto.getPuntuacionMaxima(), dto.isActivo());
    }

    public static Document toDocument(ActividadDTO dto) {
        return new Document("_id", dto.getId()).append("cursoId", dto.getIdCurso()).append("titulo", dto.getTitulo()).append("descripcion", dto.getDescripcion()).append("fechaPublicacion", dto.getFechaPublicacion()).append("fechaLimite", dto.getFechaLimite()).append("puntuacionMaxima", dto.getPuntuacionMaxima()).append("activo", dto.isActivo());
    }

    public static ActividadDTO toDTO(Document documento) {
        return new ActividadDTO(documento.getString("_id"), documento.getString("cursoId"), documento.getString("titulo"), documento.getString("descripcion"), documento.getString("fechaPublicacion"), documento.getString("fechaLimite"), documento.getDouble("puntuacionMaxima"), documento.getBoolean("activo", true));
    }

    public static Document toDocument(Actividad actividad) {
        return toDocument(toDTO(actividad));
    }

    /**
     * Convierte un documento de MongoDB en una actividad.
     *
     * @param documento documento que se desea convertir.
     * @return actividad con los datos del documento.
     */
    public static Actividad toEntity(Document documento) {
        return toEntity(toDTO(documento));
    }
}