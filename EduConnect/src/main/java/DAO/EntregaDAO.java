/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Entidades.Entrega;
import Interfaces.IEntregaDAO;
import Mappers.EntregaMapper;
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
public class EntregaDAO implements IEntregaDAO {
    private final MongoCollection<Document> coleccion;

    public EntregaDAO() {
        coleccion = MongoDBConexion.obtenerBaseDatos().getCollection("entregas");
    }

    @Override
    public boolean registrar(Entrega entrega) {
        if (entrega == null || entrega.getId() == null || entrega.getActividadId() == null || entrega.getCorreoEstudiante() == null || entrega.getContenido() == null) {
            return false;
        }

        if (buscarPorActividadYEstudiante(entrega.getActividadId(), entrega.getCorreoEstudiante()).isPresent()) {
            return false;
        }

        try {
            coleccion.insertOne(EntregaMapper.toDocument(entrega));
            return true;
        } catch (MongoWriteException e) {
            if (e.getError().getCode() == 11000) {
                return false;
            }
            throw e;
        }
    }

    @Override
    public Optional<Entrega> buscarPorId(String id) {
        Document documento = coleccion.find(Filters.and(Filters.eq("_id", id), Filters.eq("activo", true))).first();

        if (documento == null) {
            return Optional.empty();
        }

        return Optional.of(EntregaMapper.toEntity(documento));
    }

    @Override
    public Optional<Entrega> buscarPorActividadYEstudiante(String actividadId, String correoEstudiante) {
        Document documento = coleccion.find(Filters.and(Filters.eq("actividadId", actividadId), Filters.eq("correoEstudiante", correoEstudiante), Filters.eq("activo", true))).first();

        if (documento == null) {
            return Optional.empty();
        }

        return Optional.of(EntregaMapper.toEntity(documento));
    }

    @Override
    public List<Entrega> consultarPorActividad(String actividadId) {
        List<Entrega> entregas = new ArrayList<>();
        List<Document> documentos = coleccion.find(Filters.and(Filters.eq("actividadId", actividadId), Filters.eq("activo", true))).into(new ArrayList<>());

        for (Document documento : documentos) {
            entregas.add(EntregaMapper.toEntity(documento));
        }

        return entregas;
    }

    @Override
    public List<Entrega> consultarPorEstudiante(String correoEstudiante) {
        List<Entrega> entregas = new ArrayList<>();
        List<Document> documentos = coleccion.find(Filters.and(Filters.eq("correoEstudiante", correoEstudiante), Filters.eq("activo", true))).into(new ArrayList<>());

        for (Document documento : documentos) {
            entregas.add(EntregaMapper.toEntity(documento));
        }

        return entregas;
    }

    @Override
    public List<Entrega> consultarTodas() {
        List<Entrega> entregas = new ArrayList<>();
        List<Document> documentos = coleccion.find(Filters.eq("activo", true)).into(new ArrayList<>());

        for (Document documento : documentos) {
            entregas.add(EntregaMapper.toEntity(documento));
        }

        return entregas;
    }

    @Override
    public boolean actualizar(Entrega entrega) {
        if (entrega == null || entrega.getId() == null) {
            return false;
        }

        return coleccion.updateOne(Filters.and(Filters.eq("_id", entrega.getId()), Filters.eq("activo", true)), Updates.combine(Updates.set("actividadId", entrega.getActividadId()), Updates.set("correoEstudiante", entrega.getCorreoEstudiante()), Updates.set("tipo", entrega.getTipo()), Updates.set("contenido", entrega.getContenido()), Updates.set("fechaHoraEntrega", entrega.getFechaHoraEntrega()))).getMatchedCount() > 0;
    }

    @Override
    public boolean eliminar(String id) {
        return coleccion.updateOne(Filters.eq("_id", id), Updates.set("activo", false)).getMatchedCount() > 0;
    }
}
