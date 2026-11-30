/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import DTO.CursoDTO;
import Entidades.Curso;
import org.bson.Document;

/**
 *
 * @author Jorge
 */
public class CursoMapper {

    public static CursoDTO toDTO(Curso curso) {
        if (curso == null) return null;
        return new CursoDTO(curso.getId(), curso.getNombre(), curso.getDescripcion(), curso.getAreaAcademica(), curso.getPeriodoEscolar(), curso.getProfesorId(), curso.isActivo());
    }

    public static Curso toEntity(CursoDTO dto) {
        if (dto == null) return null;
        return new Curso(dto.getId(), dto.getNombre(), dto.getDescripcion(), dto.getAreaAcademica(), dto.getPeriodoEscolar(), dto.getProfesorId(), dto.isActivo());
    }

    public static Document toDocument(CursoDTO dto) {
        return new Document("_id", dto.getId()).append("nombre", dto.getNombre()).append("descripcion", dto.getDescripcion()).append("areaAcademica", dto.getAreaAcademica()).append("periodoEscolar", dto.getPeriodoEscolar()).append("profesorId", dto.getProfesorId()).append("activo", dto.isActivo());
    }

    public static CursoDTO toDTO(Document documento) {
        return new CursoDTO(documento.getString("_id"), documento.getString("nombre"), documento.getString("descripcion"), documento.getString("areaAcademica"), documento.getString("periodoEscolar"), documento.getString("profesorId"), documento.getBoolean("activo", true));
    }

    public static Document toDocument(Curso curso) {
        return toDocument(toDTO(curso));
    }

    /**
     * Convierte un documento de MongoDB en un curso.
     *
     * @param documento documento que se desea convertir.
     * @return curso con los datos del documento.
     */
    public static Curso toEntity(Document documento) {
        return toEntity(toDTO(documento));
    }
}