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
import org.bson.types.Binary;

/**
 *
 * @author Jorge
 */
public class EntregaDAO implements IEntregaDAO {
    private final MongoCollection<Document> coleccion;

    /**
     * Constructor que obtiene la colección "entregas" de la base de datos
     * MongoDB a través de la conexión configurada.
     */
    public EntregaDAO() {
        coleccion = MongoDBConexion.obtenerBaseDatos().getCollection("entregas");
    }

    /**
     * Registra una nueva entrega en la base de datos. No se registra si los
     * datos obligatorios son nulos
     *
     * @param entrega entrega que se desea registrar.
     * @return true si la entrega fue insertada, false si los
     * datos son inválidos o ya existe una entrega del estudiante para la
     * actividad.
     * @throws MongoWriteException si ocurre un error de escritura distinto al
     * de clave duplicada.
     */
    @Override
    public boolean registrar(Entrega entrega) {
        
        if (entrega == null || entrega.getId() == null || entrega.getActividadId() == null || entrega.getCorreoEstudiante() == null || entrega.getTipo() == null) {
            return false;
        }

        if ("Archivo".equalsIgnoreCase(entrega.getTipo())) {
            if (entrega.getArchivo() == null || entrega.getArchivo().length == 0 || entrega.getNombreArchivo() == null || entrega.getNombreArchivo().isBlank()) {
                return false;
            }
        } else if ("URL".equalsIgnoreCase(entrega.getTipo())) {
            if (entrega.getContenido() == null || entrega.getContenido().isBlank()) {
                return false;
            }
        } else {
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

    /**
     * Busca una entrega activa por su identificador.
     *
     * @param id identificador de la entrega.
     * @return un {@link Optional} con la entrega si existe y está activa;
     * vacío en caso contrario.
     */
    @Override
    public Optional<Entrega> buscarPorId(String id) {
        Document documento = coleccion.find(Filters.and(Filters.eq("_id", id), Filters.eq("activo", true))).first();

        if (documento == null) {
            return Optional.empty();
        }

        return Optional.of(EntregaMapper.toEntity(documento));
    }

    /**
     * Busca la entrega activa de un estudiante para una actividad específica.
     *
     * @param actividadId identificador de la actividad.
     * @param correoEstudiante correo del estudiante.
     * @return un {@link Optional} con la entrega si existe y está activa;
     * vacío en caso contrario.
     */
    @Override
    public Optional<Entrega> buscarPorActividadYEstudiante(String actividadId, String correoEstudiante) {
        Document documento = coleccion.find(Filters.and(Filters.eq("actividadId", actividadId), Filters.eq("correoEstudiante", correoEstudiante), Filters.eq("activo", true))).first();

        if (documento == null) {
            return Optional.empty();
        }

        return Optional.of(EntregaMapper.toEntity(documento));
    }

    /**
     * Consulta todas las entregas activas de una actividad.
     *
     * @param actividadId identificador de la actividad.
     * @return lista de entregas activas de la actividad; vacía si no hay
     * ninguna.
     */
    @Override
    public List<Entrega> consultarPorActividad(String actividadId) {
        List<Entrega> entregas = new ArrayList<>();
        List<Document> documentos = coleccion.find(Filters.and(Filters.eq("actividadId", actividadId), Filters.eq("activo", true))).into(new ArrayList<>());

        for (Document documento : documentos) {
            entregas.add(EntregaMapper.toEntity(documento));
        }

        return entregas;
    }

    /**
     * Consulta todas las entregas activas realizadas por un estudiante.
     *
     * @param correoEstudiante correo del estudiante.
     * @return lista de entregas activas del estudiante; vacía si no hay
     * ninguna.
     */
    @Override
    public List<Entrega> consultarPorEstudiante(String correoEstudiante) {
        List<Entrega> entregas = new ArrayList<>();
        List<Document> documentos = coleccion.find(Filters.and(Filters.eq("correoEstudiante", correoEstudiante), Filters.eq("activo", true))).into(new ArrayList<>());

        for (Document documento : documentos) {
            entregas.add(EntregaMapper.toEntity(documento));
        }

        return entregas;
    }

    /**
     * Consulta todas las entregas activas registradas.
     *
     * @return lista de todas las entregas activas; vacía si no hay ninguna.
     */
    @Override
    public List<Entrega> consultarTodas() {
        List<Entrega> entregas = new ArrayList<>();
        List<Document> documentos = coleccion.find(Filters.eq("activo", true)).into(new ArrayList<>());

        for (Document documento : documentos) {
            entregas.add(EntregaMapper.toEntity(documento));
        }

        return entregas;
    }

    /**
     * Actualiza los datos de una entrega activa existente (actividad,
     * estudiante, tipo, contenido y fecha y hora de entrega).
     *
     * @param entrega entrega con los datos actualizados; su id identifica el
     * documento a modificar.
     * @return true si se encontró la entrega activa, false si
     * los datos son inválidos o no existe.
     */
    @Override
    public boolean actualizar(Entrega entrega) {
        if (entrega == null || entrega.getId() == null) {
            return false;
        }

        byte[] datosArchivo = entrega.getArchivo();
        Binary binario = datosArchivo != null ? new Binary(datosArchivo) : null;
        return coleccion.updateOne(Filters.and(Filters.eq("_id", entrega.getId()), Filters.eq("activo", true)), Updates.combine(Updates.set("actividadId", entrega.getActividadId()), Updates.set("correoEstudiante", entrega.getCorreoEstudiante()), Updates.set("tipo", entrega.getTipo()), Updates.set("contenido", entrega.getContenido()), Updates.set("nombreArchivo", entrega.getNombreArchivo()), Updates.set("archivo", binario), Updates.set("fechaHoraEntrega", entrega.getFechaHoraEntrega()))).getMatchedCount() > 0;
    }

    /**
     * Elimina lógicamente una entrega marcándola como inactiva
     *
     * @param id identificador de la entrega a eliminar.
     * @return {@code true} si se encontró la entrega; {@code false} si no
     * existe.
     */
    @Override
    public boolean eliminar(String id) {
        return coleccion.updateOne(Filters.eq("_id", id), Updates.set("activo", false)).getMatchedCount() > 0;
    }
}
