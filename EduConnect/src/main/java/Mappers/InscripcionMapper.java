/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import DTO.InscripcionDTO;
import Entidades.Inscripcion;
import org.bson.Document;

/**
 *
 * @author Jorge
 */
public class InscripcionMapper {

    public static InscripcionDTO toDTO(Inscripcion inscripcion) {
        if (inscripcion == null) return null;
        return new InscripcionDTO(inscripcion.getId(), inscripcion.getEstudianteId(), inscripcion.getCursoId(), inscripcion.getFechaInscripcion(), inscripcion.isActivo());
    }

    public static Inscripcion toEntity(InscripcionDTO dto) {
        if (dto == null) return null;
        return new Inscripcion(dto.getId(), dto.getEstudianteId(), dto.getCursoId(), dto.getFechaInscripcion(), dto.isActivo());
    }

    public static Document toDocument(InscripcionDTO dto) {
        return new Document("_id", dto.getId()).append("estudianteId", dto.getEstudianteId()).append("cursoId", dto.getCursoId()).append("fechaInscripcion", dto.getFechaInscripcion()).append("activo", dto.isActivo());
    }

    public static InscripcionDTO toDTO(Document documento) {
        return new InscripcionDTO(documento.getString("_id"), documento.getString("estudianteId"), documento.getString("cursoId"), documento.getDate("fechaInscripcion"), documento.getBoolean("activo", true));
    }

    public static Document toDocument(Inscripcion inscripcion) {
        return toDocument(toDTO(inscripcion));
    }

    /**
     * Convierte un documento de MongoDB en una inscripción.
     *
     * @param documento documento que se desea convertir.
     * @return inscripción con los datos del documento.
     */
    public static Inscripcion toEntity(Document documento) {
        return toEntity(toDTO(documento));
    }
    
}
