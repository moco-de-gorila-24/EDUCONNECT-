/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import Entidades.Entrega;
import org.bson.Document;

/**
 *
 * @author Jorge
 */
public class EntregaMapper {

    /**
     * Convierte una entrega en un documento BSON.
     */
    public static Document toDocument(Entrega entrega) {
        return new Document("_id", entrega.getId()).append("actividadId", entrega.getActividadId()).append("correoEstudiante", entrega.getCorreoEstudiante()).append("tipo", entrega.getTipo()).append("contenido", entrega.getContenido()).append("fechaHoraEntrega", entrega.getFechaHoraEntrega()).append("activo", entrega.isActivo());
    }

    /**
     * Convierte un documento BSON en una entidad Entrega.
     */
    public static Entrega toEntity(Document documento) {
        return new Entrega(documento.getString("_id"), documento.getString("actividadId"), documento.getString("correoEstudiante"), documento.getString("tipo"), documento.getString("contenido"), documento.getDate("fechaHoraEntrega"), documento.getBoolean("activo", true));
    }
}
