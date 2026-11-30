/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import Entidades.Curso;
import org.bson.Document;

/**
 *
 * @author Jorge
 */
public class CursoMapper {
    /**
     * Convierte un curso en un documento de MongoDB.
     *
     * @param curso curso que se desea convertir.
     * @return documento con los datos del curso.
     */
    public static Document toDocument(Curso curso) {
        return new Document("_id", curso.getId()).append("nombre", curso.getNombre()).append("descripcion", curso.getDescripcion()).append("areaAcademica", curso.getAreaAcademica()).append("periodoEscolar", curso.getPeriodoEscolar()).append("profesorId", curso.getProfesorId()).append("activo", curso.isActivo());
    }

    /**
     * Convierte un documento de MongoDB en un curso.
     *
     * @param documento documento que se desea convertir.
     * @return curso con los datos del documento.
     */
    public static Curso toEntity(Document documento) {
        return new Curso(documento.getString("_id"), documento.getString("nombre"), documento.getString("descripcion"), documento.getString("areaAcademica"), documento.getString("periodoEscolar"), documento.getString("profesorId"), documento.getBoolean("activo", true));
    }
}