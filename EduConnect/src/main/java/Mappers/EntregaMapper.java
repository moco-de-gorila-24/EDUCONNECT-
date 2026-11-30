/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import DTO.EntregaDTO;
import Entidades.Entrega;
import org.bson.Document;

/**
 *
 * @author Jorge
 */
public class EntregaMapper {

    public static EntregaDTO toDTO(Entrega entrega) {
        if (entrega == null) return null;
        return new EntregaDTO(entrega.getId(), entrega.getActividadId(), entrega.getCorreoEstudiante(), entrega.getTipo(), entrega.getContenido(), entrega.getFechaHoraEntrega(), entrega.isActivo());
    }

    public static Entrega toEntity(EntregaDTO dto) {
        if (dto == null) return null;
        return new Entrega(dto.getId(), dto.getActividadId(), dto.getCorreoEstudiante(), dto.getTipo(), dto.getContenido(), dto.getFechaHoraEntrega(), dto.isActivo());
    }

    public static Document toDocument(EntregaDTO dto) {
        return new Document("_id", dto.getId()).append("actividadId", dto.getActividadId()).append("correoEstudiante", dto.getCorreoEstudiante()).append("tipo", dto.getTipo()).append("contenido", dto.getContenido()).append("fechaHoraEntrega", dto.getFechaHoraEntrega()).append("activo", dto.isActivo());
    }

    public static EntregaDTO toDTO(Document documento) {
        return new EntregaDTO(documento.getString("_id"), documento.getString("actividadId"), documento.getString("correoEstudiante"), documento.getString("tipo"), documento.getString("contenido"), documento.getDate("fechaHoraEntrega"), documento.getBoolean("activo", true));
    }

    public static Document toDocument(Entrega entrega) {
        return toDocument(toDTO(entrega));
    }

    /**
     * Convierte un documento BSON en una entidad Entrega.
     */
    public static Entrega toEntity(Document documento) {
        return toEntity(toDTO(documento));
    }
}
