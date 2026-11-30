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

    public CalificacionDAO() {
        coleccion = MongoDBConexion.obtenerBaseDatos().getCollection("calificaciones");
    }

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

    @Override
    public Optional<Calificacion> buscarPorId(String id) {
        Document documento = coleccion.find(Filters.and(Filters.eq("_id", id), Filters.eq("activo", true))).first();

        if (documento == null) {
            return Optional.empty();
        }

        return Optional.of(CalificacionMapper.toEntity(documento));
    }

    @Override
    public Optional<Calificacion> buscarPorEntrega(String entregaId) {
        Document documento = coleccion.find(Filters.and(Filters.eq("entregaId", entregaId), Filters.eq("activo", true))).first();

        if (documento == null) {
            return Optional.empty();
        }

        return Optional.of(CalificacionMapper.toEntity(documento));
    }

    @Override
    public List<Calificacion> consultarPorEstudiante(String correoEstudiante) {
        List<Calificacion> calificaciones = new ArrayList<>();
        List<Document> documentos = coleccion.find(Filters.and(Filters.eq("correoEstudiante", correoEstudiante), Filters.eq("activo", true))).into(new ArrayList<>());

        for (Document documento : documentos) {
            calificaciones.add(CalificacionMapper.toEntity(documento));
        }

        return calificaciones;
    }

    @Override
    public List<Calificacion> consultarTodas() {
        List<Calificacion> calificaciones = new ArrayList<>();
        List<Document> documentos = coleccion.find(Filters.eq("activo", true)).into(new ArrayList<>());

        for (Document documento : documentos) {
            calificaciones.add(CalificacionMapper.toEntity(documento));
        }

        return calificaciones;
    }

    @Override
    public boolean actualizar(Calificacion calificacion) {
        if (calificacion == null || calificacion.getId() == null || calificacion.getCalificacion() < 0) {
            return false;
        }

        return coleccion.updateOne(Filters.and(Filters.eq("_id", calificacion.getId()), Filters.eq("activo", true)), Updates.combine(Updates.set("calificacion", calificacion.getCalificacion()), Updates.set("observaciones", calificacion.getObservaciones()), Updates.set("fechaCalificacion", calificacion.getFechaCalificacion()))).getMatchedCount() > 0;
    }

    @Override
    public boolean eliminar(String id) {
        return coleccion.updateOne(Filters.eq("_id", id), Updates.set("activo", false)).getMatchedCount() > 0;
    }
}
