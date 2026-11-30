/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Entidades.Inscripcion;
import Entidades.TipoUsuario;
import Interfaces.IInscripcionDAO;
import Mappers.InscripcionMapper;
import Persistencia.MongoDBConexion;
import com.mongodb.MongoWriteException;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.bson.Document;

/**
 *
 * @author Jorge
 */
public class InscripcionDAO implements IInscripcionDAO {
    private final MongoCollection<Document> coleccion;

    /**
     * Constructor que obtiene la colección "inscripciones" de la base de datos
     * MongoDB a través de la conexión configurada.
     */
    public InscripcionDAO() {
        coleccion = MongoDBConexion.obtenerBaseDatos().getCollection("inscripciones");
    }

    /**
     * Inscribe a un estudiante en un curso, generando un identificador único y
     * la fecha de inscripción actual. No se inscribe si el estudiante ya está
     * inscrito o si ocurre una clave duplicada (código 11000).
     *
     * @param estudianteId identificador del estudiante.
     * @param cursoId identificador del curso.
     * @return true si la inscripción fue creada, false si el
     * estudiante ya estaba inscrito en el curso.
     * @throws MongoWriteException si ocurre un error de escritura distinto al
     * de clave duplicada.
     */
    @Override
    public boolean inscribir(String estudianteId, String cursoId) {
        if (estaInscrito(estudianteId, cursoId)) {
            return false;
        }

        Inscripcion inscripcion = new Inscripcion(UUID.randomUUID().toString(), estudianteId, cursoId, new Date(), true);
        Document documento = InscripcionMapper.toDocument(inscripcion);

        try {
            coleccion.insertOne(documento);
            return true;

        } catch (MongoWriteException e) {
            // el codigo 11000 significa indice duplicado
            if (e.getError().getCode() == 11000) {
                return false;
            }

            throw e;
        }
    }
    
    @Override
    public boolean darDeBajaAlumno(
            String estudianteCorreo,
            String cursoId,
            String profesorCorreo) {

        if (estudianteCorreo == null || cursoId == null || profesorCorreo == null) {
            return false;
        }

        var profesor = new UsuarioDAO().buscarPorCorreo(profesorCorreo);
        if (profesor.isEmpty()
                || profesor.get().getTipoUsuario() != TipoUsuario.PROFESOR) {
            return false;
        }

        var curso = new CursoDAO().buscarPorId(cursoId);
        if (curso.isEmpty()
                || !profesorCorreo.equalsIgnoreCase(curso.get().getProfesorId())) {
            return false;
        }

        var estudiante = new UsuarioDAO().buscarPorCorreo(estudianteCorreo);
        if (estudiante.isEmpty()
                || estudiante.get().getTipoUsuario() != TipoUsuario.ESTUDIANTE) {
            return false;
        }
        return cancelarInscripcion(estudianteCorreo, cursoId);
    }

    /**
     * Verifica si un estudiante tiene una inscripción activa en un curso.
     *
     * @param estudianteId identificador del estudiante.
     * @param cursoId identificador del curso.
     * @return true si existe una inscripción activa, false en
     * caso contrario.
     */
    @Override
    public boolean estaInscrito(String estudianteId, String cursoId) {
        Document documento = coleccion.find(Filters.and(Filters.eq("estudianteId", estudianteId), Filters.eq("cursoId", cursoId), Filters.eq("activo", true))).first();
        return documento != null;
    }

    /**
     * Consulta todas las inscripciones activas de un estudiante.
     *
     * @param estudianteId identificador del estudiante.
     * @return lista de inscripciones activas del estudiante; vacía si no hay
     * ninguna.
     */
    @Override
    public List<Inscripcion> consultarPorEstudiante(String estudianteId) {
        List<Inscripcion> inscripciones = new ArrayList<>();
        List<Document> documentos = coleccion.find(Filters.and(Filters.eq("estudianteId", estudianteId), Filters.eq("activo", true))).into(new ArrayList<>());

        for (Document documento : documentos) {
            inscripciones.add(InscripcionMapper.toEntity(documento));
        }

        return inscripciones;
    }

    /**
     * Consulta todas las inscripciones activas de un curso.
     *
     * @param cursoId identificador del curso.
     * @return lista de inscripciones activas del curso; vacía si no hay
     * ninguna.
     */
    @Override
    public List<Inscripcion> consultarPorCurso(String cursoId) {
        List<Inscripcion> inscripciones = new ArrayList<>();
        List<Document> documentos = coleccion.find(Filters.and(Filters.eq("cursoId", cursoId), Filters.eq("activo", true))).into(new ArrayList<>());

        for (Document documento : documentos) {
            inscripciones.add(InscripcionMapper.toEntity(documento));
        }

        return inscripciones;
    }

    /**
     * Busca una inscripción activa por su identificador.
     *
     * @param id identificador de la inscripción.
     * @return un {@link Optional} con la inscripción si existe y está activa;
     * vacío en caso contrario.
     */
    @Override
    public Optional<Inscripcion> buscarPorId(String id) {
        Document documento = coleccion.find(Filters.and(Filters.eq("_id", id), Filters.eq("activo", true))).first();

        if (documento == null) {
            return Optional.empty();
        }

        return Optional.of(InscripcionMapper.toEntity(documento));
    }

    /**
     * Cancela lógicamente la inscripción activa de un estudiante en un curso
     * marcándola como inactiva
     *
     * @param estudianteId identificador del estudiante.
     * @param cursoId identificador del curso.
     * @return true si se encontró la inscripción actival, false
     * si no existe.
     */
    @Override
    public boolean cancelarInscripcion(String estudianteId, String cursoId) {
        return coleccion.updateOne(Filters.and(Filters.eq("estudianteId", estudianteId), Filters.eq("cursoId", cursoId), Filters.eq("activo", true)), Updates.set("activo", false)).getMatchedCount() > 0;
    }
}
