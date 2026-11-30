/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import Entidades.Inscripcion;
import org.bson.Document;

/**
 *
 * @author Jorge
 */
public class InscripcionMapper {
    /**
     * Convierte una inscripción en un documento de MongoDB.
     *
     * @param inscripcion inscripción que se desea convertir.
     * @return documento con los datos de la inscripción.
     */
    public static Document toDocument(Inscripcion inscripcion) {
        return new Document("_id", inscripcion.getId()).append("estudianteId", inscripcion.getEstudianteId()).append("cursoId", inscripcion.getCursoId()).append("fechaInscripcion", inscripcion.getFechaInscripcion()).append("activo", inscripcion.isActivo());
    }

    /**
     * Convierte un documento de MongoDB en una inscripción.
     *
     * @param documento documento que se desea convertir.
     * @return inscripción con los datos del documento.
     */
    public static Inscripcion toEntity(Document documento) {
        return new Inscripcion(documento.getString("_id"), documento.getString("estudianteId"), documento.getString("cursoId"), documento.getDate("fechaInscripcion"), documento.getBoolean("activo", true));
    }

}
