/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Entidades.Calificacion;
import Interfaces.ICalificacionDAO;
import Mappers.CalificacionMapper;
import Persistencia.MongoDBConexion;
import com.mongodb.MongoWriteException;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.bson.Document;

/**
 *
 * @author Jorge
 */
public class CalificacionDAO implements ICalificacionDAO {
    private final MongoCollection<Document> coleccion;

    /**
     * Constructor que obtiene la colección "calificaciones" de la base de
     * datos MongoDB a través de la conexión configurada.
     */
    public CalificacionDAO() {
        coleccion = MongoDBConexion.obtenerBaseDatos().getCollection("calificaciones");
    }

    /**
     * Registra una nueva calificación en la base de datos. No se registra si
     * los datos obligatorios son nulos
     *
     * @param calificacion calificación que se desea registrar.
     * @return {@code true} si la calificación fue insertada; {@code false} si
     * los datos son inválidos o ya existe una calificación para la entrega.
     * @throws MongoWriteException si ocurre un error de escritura distinto al
     * de clave duplicada.
     */
    @Override
    public boolean registrar(Calificacion calificacion) {
        if (calificacion == null || calificacion.getId() == null || calificacion.getEntregaId() == null || calificacion.getCorreoEstudiante() == null || calificacion.getCalificacion() < 0) {
            return false;
        }

        if (buscarPorEntrega(calificacion.getEntregaId()).isPresent()) {
            return false;
        }

        try {
            coleccion.insertOne(CalificacionMapper.toDocument(calificacion));
            return true;
        } catch (MongoWriteException e) {
            if (e.getError().getCode() == 11000) {
                return false;
            }
            throw e;
        }
    }

    /**
     * Busca una calificación activa por su identificador.
     *
     * @param id identificador de la calificación.
     * @return un {@link Optional} con la calificación si existe y está activa;
     * vacío en caso contrario.
     */
    @Override
    public Optional<Calificacion> buscarPorId(String id) {
        Document documento = coleccion.find(Filters.and(Filters.eq("_id", id), Filters.eq("activo", true))).first();

        if (documento == null) {
            return Optional.empty();
        }

        return Optional.of(CalificacionMapper.toEntity(documento));
    }

    /**
     * Busca la calificación activa asociada a una entrega.
     *
     * @param entregaId identificador de la entrega.
     * @return un {@link Optional} con la calificación si existe y está activa;
     * vacío en caso contrario.
     */
    @Override
    public Optional<Calificacion> buscarPorEntrega(String entregaId) {
        Document documento = coleccion.find(Filters.and(Filters.eq("entregaId", entregaId), Filters.eq("activo", true))).first();

        if (documento == null) {
            return Optional.empty();
        }

        return Optional.of(CalificacionMapper.toEntity(documento));
    }

    /**
     * Consulta todas las calificaciones activas de un estudiante.
     *
     * @param correoEstudiante correo del estudiante.
     * @return lista de calificaciones activas del estudiante; vacía si no hay
     * ninguna.
     */
    @Override
    public List<Calificacion> consultarPorEstudiante(String correoEstudiante) {
        List<Calificacion> calificaciones = new ArrayList<>();
        List<Document> documentos = coleccion.find(Filters.and(Filters.eq("correoEstudiante", correoEstudiante), Filters.eq("activo", true))).into(new ArrayList<>());

        for (Document documento : documentos) {
            calificaciones.add(CalificacionMapper.toEntity(documento));
        }

        return calificaciones;
    }

    /**
     * Consulta todas las calificaciones activas registradas.
     *
     * @return lista de todas las calificaciones activas; vacía si no hay
     * ninguna.
     */
    @Override
    public List<Calificacion> consultarTodas() {
        List<Calificacion> calificaciones = new ArrayList<>();
        List<Document> documentos = coleccion.find(Filters.eq("activo", true)).into(new ArrayList<>());

        for (Document documento : documentos) {
            calificaciones.add(CalificacionMapper.toEntity(documento));
        }

        return calificaciones;
    }

    /**
     * Actualiza la calificación, las observaciones y la fecha de calificación
     * de una calificación activa existente.
     *
     * @param calificacion calificación con los datos actualizados; su id
     * identifica el documento a modificar.
     * @return {@code true} si se encontró la calificación activa; {@code false}
     * si los datos son inválidos o no existe.
     */
    @Override
    public boolean actualizar(Calificacion calificacion) {
        if (calificacion == null || calificacion.getId() == null || calificacion.getCalificacion() < 0) {
            return false;
        }

        return coleccion.updateOne(Filters.and(Filters.eq("_id", calificacion.getId()), Filters.eq("activo", true)), Updates.combine(Updates.set("calificacion", calificacion.getCalificacion()), Updates.set("observaciones", calificacion.getObservaciones()), Updates.set("fechaCalificacion", calificacion.getFechaCalificacion()))).getMatchedCount() > 0;
    }

    /**
     * Elimina lógicamente una calificación marcándola como inactiva
     * ({@code activo = false}); el documento no se borra de la base de datos.
     *
     * @param id identificador de la calificación a eliminar.
     * @return {@code true} si se encontró la calificación; {@code false} si no
     * existe.
     */
    @Override
    public boolean eliminar(String id) {
        return coleccion.updateOne(Filters.eq("_id", id), Updates.set("activo", false)).getMatchedCount() > 0;
    }
}
