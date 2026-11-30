/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Entidades.Curso;
import Interfaces.ICursoDAO;
import Mappers.CursoMapper;
import Persistencia.MongoDBConexion;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import org.bson.Document;

/**
 *
 * @author Jorge
 */
public class CursoDAO implements ICursoDAO {
    private final MongoCollection<Document> coleccion;

    /**
     * Constructor que obtiene la colección "cursos" de la base de datos
     * MongoDB a través de la conexión configurada.
     */
    public CursoDAO() {
        coleccion = MongoDBConexion.obtenerBaseDatos().getCollection("cursos");
    }

    /**
     * Registra un nuevo curso en la base de datos, agregando la fecha de
     * creación actual.
     *
     * @param curso curso que se desea registrar.
     * @return {@code true} una vez que el curso fue insertado.
     */
    @Override
    public boolean registrar(Curso curso) {
        Document documento = CursoMapper.toDocument(curso);
        documento.append("fechaCreacion", new Date());
        coleccion.insertOne(documento);

        return true;
    }

    /**
     * Busca un curso activo por su identificador.
     *
     * @param id identificador del curso.
     * @return un {@link Optional} con el curso si existe y está activo; vacío
     * en caso contrario.
     */
    @Override
    public Optional<Curso> buscarPorId(String id) {
        Document documento = coleccion.find(Filters.and(Filters.eq("_id", id), Filters.ne("activo", false))).first();

        if (documento == null) {
            return Optional.empty();
        }

        return Optional.of(CursoMapper.toEntity(documento));
    }

    /**
     * Consulta todos los cursos activos que imparte un profesor.
     *
     * @param profesorId identificador del profesor.
     * @return lista de cursos activos del profesor; vacía si no hay ninguno.
     */
    @Override
    public List<Curso> consultarPorProfesor(String profesorId) {
        List<Curso> cursos = new ArrayList<>();
        List<Document> documentos = coleccion.find(Filters.and(Filters.eq("profesorId", profesorId), Filters.ne("activo", false))).into(new ArrayList<>());

        for (Document documento : documentos) {
            cursos.add(CursoMapper.toEntity(documento));
        }

        return cursos;
    }

    /**
     * Consulta todos los cursos activos registrados.
     *
     * @return lista de todos los cursos activos; vacía si no hay ninguno.
     */
    @Override
    public List<Curso> consultarTodos() {
        List<Curso> cursos = new ArrayList<>();
        List<Document> documentos = coleccion.find(Filters.ne("activo", false)).into(new ArrayList<>());

        for (Document documento : documentos) {
            cursos.add(CursoMapper.toEntity(documento));
        }

        return cursos;
    }

    /**
     * Actualiza los datos de un curso existente (nombre, descripción, área
     * académica, periodo escolar, profesor y estado activo).
     *
     * @param curso curso con los datos actualizados; su id identifica el
     * documento a modificar.
     * @return {@code true} si se encontró el curso; {@code false} si no
     * existe.
     */
    @Override
    public boolean actualizar(Curso curso) {
        return coleccion.updateOne(Filters.eq("_id", curso.getId()), Updates.combine(Updates.set("nombre", curso.getNombre()), Updates.set("descripcion", curso.getDescripcion()), Updates.set("areaAcademica", curso.getAreaAcademica()), Updates.set("periodoEscolar", curso.getPeriodoEscolar()), Updates.set("profesorId", curso.getProfesorId()), Updates.set("activo", curso.isActivo()))).getMatchedCount() > 0;
    }

    /**
     * Elimina un curso marcándolo como inactivo
     *
     * @param id identificador del curso a eliminar.
     * @return true si se encontró el curso false si no
     * existe.
     */
    @Override
    public boolean eliminar(String id) {
        return coleccion.updateOne(Filters.eq("_id", id), Updates.set("activo", false)).getMatchedCount() > 0;
    }
}
