/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import DTO.UsuarioDTO;
import Entidades.TipoUsuario;
import Entidades.Usuario;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Date;
import org.bson.Document;

/**
 *
 * @author Jorge
 */
public class UsuarioMapper {

    public static UsuarioDTO toDTO(Usuario usuario) {
        if (usuario == null) return null;
        return new UsuarioDTO(usuario.getId(), usuario.getNombre(), usuario.getCorreo(), usuario.getTelefono(), usuario.getPasswordHash(), usuario.getFechaNacimiento(), usuario.getTipoUsuario(), usuario.isActivo());
    }

    public static Usuario toEntity(UsuarioDTO dto) {
        if (dto == null) return null;
        return new Usuario(dto.getId(), dto.getNombre(), dto.getCorreo(), dto.getTelefono(), dto.getPasswordHash(), dto.getFechaNacimiento(), dto.getTipoUsuario(), dto.isActivo());
    }

    public static Document toDocument(UsuarioDTO dto) {
        Date fechaNacimiento = Date.from(dto.getFechaNacimiento().atStartOfDay(ZoneOffset.UTC).toInstant());
        return new Document("_id", dto.getId()).append("nombre", dto.getNombre()).append("correo", dto.getCorreo()).append("telefono", dto.getTelefono()).append("passwordHash", dto.getPasswordHash()).append("fechaNacimiento", fechaNacimiento).append("tipoUsuario", dto.getTipoUsuario().name()).append("activo", dto.isActivo());
    }

    public static UsuarioDTO toDTO(Document documento) {
        Date fecha = documento.getDate("fechaNacimiento");
        LocalDate fechaNacimiento = fecha.toInstant().atZone(ZoneOffset.UTC).toLocalDate();
        return new UsuarioDTO(documento.getString("_id"), documento.getString("nombre"), documento.getString("correo"), documento.getString("telefono"), documento.getString("passwordHash"), fechaNacimiento, TipoUsuario.valueOf(documento.getString("tipoUsuario")), documento.getBoolean("activo", true));
    }

    public static Document toDocument(Usuario usuario) {
        return toDocument(toDTO(usuario));
    }

    public static Usuario toEntity(Document documento) {
        return toEntity(toDTO(documento));
    }
}