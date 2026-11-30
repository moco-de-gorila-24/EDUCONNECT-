/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Entidades.Actividad;
import Interfaces.IActividadDAO;
import Mappers.ActividadMapper;
import Persistencia.MongoDBConexion;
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
public class ActividadDAO implements IActividadDAO {
    private final MongoCollection<Document> coleccion;

    /**
     * Constructor que obtiene la colección "actividades" de la base de datos
     * MongoDB a través de la conexión configurada.
     */
    public ActividadDAO() {
        coleccion = MongoDBConexion.obtenerBaseDatos().getCollection("actividades");
    }

    /**
     * Registra una nueva actividad en la base de datos.
     *
     * @param actividad actividad que se desea registrar.
     * @return {@code true} una vez que la actividad fue insertada.
     */
    @Override
    public boolean registrar(Actividad actividad) {
        Document documento = ActividadMapper.toDocument(actividad);
        coleccion.insertOne(documento);
        return true;
    }

    /**
     * Busca una actividad activa por su identificador.
     *
     * @param id identificador de la actividad.
     * @return un {@link Optional} con la actividad si existe y está activa;
     * vacío en caso contrario.
     */
    @Override
    public Optional<Actividad> buscarPorId(String id) {
        Document documento = coleccion.find(Filters.and(Filters.eq("_id", id), Filters.ne("activo", false))).first();

        if (documento == null) {
            return Optional.empty();
        }

        return Optional.of(ActividadMapper.toEntity(documento));
    }

    /**
     * Consulta todas las actividades activas que pertenecen a un curso.
     *
     * @param idCurso identificador del curso.
     * @return lista de actividades activas del curso; vacía si no hay ninguna.
     */
    @Override
    public List<Actividad> consultarPorCurso(String idCurso) {
        List<Actividad> actividades = new ArrayList<>();
        List<Document> documentos = coleccion.find(Filters.and(Filters.eq("cursoId", idCurso), Filters.ne("activo", false))).into(new ArrayList<>());

        for (Document documento : documentos) {
            actividades.add(ActividadMapper.toEntity(documento));
        }

        return actividades;
    }

    /**
     * Consulta todas las actividades activas registradas.
     *
     * @return lista de todas las actividades activas; vacía si no hay ninguna.
     */
    @Override
    public List<Actividad> consultarTodas() {
        List<Actividad> actividades = new ArrayList<>();
        List<Document> documentos = coleccion.find(Filters.ne("activo", false)).into(new ArrayList<>());

        for (Document documento : documentos) {
            actividades.add(ActividadMapper.toEntity(documento));
        }

        return actividades;
    }

    /**
     * Actualiza los datos de una actividad existente (curso, título,
     * descripción, fechas, puntuación máxima y estado activo).
     *
     * @param actividad actividad con los datos actualizados; su id identifica
     * el documento a modificar.
     * @return {@code true} si se encontró la actividad; {@code false} si no
     * existe.
     */
    @Override
    public boolean actualizar(Actividad actividad) {
        return coleccion.updateOne(Filters.eq("_id", actividad.getId()), Updates.combine(Updates.set("cursoId", actividad.getIdCurso()), Updates.set("titulo", actividad.getTitulo()), Updates.set("descripcion", actividad.getDescripcion()), Updates.set("fechaPublicacion", actividad.getFechaPublicacion()), Updates.set("fechaLimite", actividad.getFechaLimite()), Updates.set("puntuacionMaxima", actividad.getPuntuacionMaxima()), Updates.set("activo", actividad.isActivo()))).getMatchedCount() > 0;
    }

    /**
     * Elimina lógicamente una actividad marcándola como inactiva
     * ({@code activo = false}); el documento no se borra de la base de datos.
     *
     * @param id identificador de la actividad a eliminar.
     * @return {@code true} si se encontró la actividad; {@code false} si no
     * existe.
     */
    @Override
    public boolean eliminar(String id) {
        return coleccion.updateOne(Filters.eq("_id", id), Updates.set("activo", false)).getMatchedCount() > 0;
    }
}
