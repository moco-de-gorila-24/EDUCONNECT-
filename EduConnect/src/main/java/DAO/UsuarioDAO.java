/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Interfaces.IUsuarioDAO;
import Entidades.Usuario;
import Excepciones.DatosDuplicadosException;
import Mappers.UsuarioMapper;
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
public class UsuarioDAO implements IUsuarioDAO {
    private final MongoCollection<Document> coleccion;

    /**
     * Constructor que obtiene la colección "usuarios" de la base de datos
     * MongoDB a través de la conexión configurada.
     */
    public UsuarioDAO() {
        coleccion = MongoDBConexion.obtenerBaseDatos().getCollection("usuarios");
    }

    /**
     * Registra un nuevo usuario en la base de datos, agregando la fecha de
     * registro actual.
     *
     * @param usuario usuario que se desea registrar.
     * @return  una vez que el usuario fue insertado.
     * @throws DatosDuplicadosException si ya existe un usuario con el mismo
     * correo (clave duplicada, código 11000).
     * @throws MongoWriteException si ocurre un error de escritura distinto al
     * de clave duplicada.
     */
    @Override
    public boolean registrar(Usuario usuario) throws DatosDuplicadosException {
        Document documento = UsuarioMapper.toDocument(usuario);
        documento.append("fechaRegistro", new java.util.Date());

        try {
            coleccion.insertOne(documento);
            return true;
        } catch (MongoWriteException e) {
            if (e.getError().getCode() == 11000) {
                throw new DatosDuplicadosException("Ya existe un usuario con ese correo.");
            }

            throw e;
        }
    }

    /**
     * Busca un usuario activo por su identificador.
     *
     * @param id identificador del usuario.
     * @return un {@link Optional} con el usuario si existe y está activo;
     * vacío en caso contrario.
     */
    @Override
    public Optional<Usuario> buscarPorId(String id) {
        Document documento = coleccion.find(Filters.and(Filters.eq("_id", id), Filters.eq("activo", true))).first();

        if (documento == null) {
            return Optional.empty();
        }

        return Optional.of(UsuarioMapper.toEntity(documento)
        );
    }

    /**
     * Busca un usuario activo por su correo electrónico. El correo se
     * normaliza (se eliminan espacios y se convierte a minúsculas) antes de
     * realizar la búsqueda.
     *
     * @param correo correo electrónico del usuario.
     * @return un Optional con el usuario si existe y está activo,
     * vacío en caso contrario.
     */
    @Override
    public Optional<Usuario> buscarPorCorreo(String correo) {
        String correoNormalizado = correo.trim().toLowerCase();
        Document documento = coleccion.find(Filters.and(Filters.eq("correo", correoNormalizado), Filters.eq("activo", true))).first();

        if (documento == null) {
            return Optional.empty();
        }

        return Optional.of(UsuarioMapper.toEntity(documento));
    }

    /**
     * Consulta todos los usuarios activos registrados.
     *
     * @return lista de todos los usuarios activos; vacía si no hay ninguno.
     */
    @Override
    public List<Usuario> consultarTodos() {
        List<Usuario> usuarios = new ArrayList<>();
        List<Document> documentos = coleccion.find(Filters.eq("activo", true)).into(new ArrayList<>());

        for (Document documento : documentos) {
            usuarios.add(UsuarioMapper.toEntity(documento));
        }

        return usuarios;
    }

    /**
     * Actualiza los datos de un usuario existente (nombre, correo, teléfono,
     * hash de contraseña, fecha de nacimiento, tipo de usuario y estado
     * activo).
     *
     * @param usuario usuario con los datos actualizados; su id identifica el
     * documento a modificar.
     * @return true si se encontró el usuario, false si no
     * existe.
     * @throws DatosDuplicadosException si el correo ya pertenece a otro
     * usuario.
     * @throws MongoWriteException si ocurre un error de escritura distinto al
     * de clave duplicada.
     */
    @Override
    public boolean actualizar(Usuario usuario) throws DatosDuplicadosException {
        Document documento = UsuarioMapper.toDocument(usuario);
        documento.remove("_id");

        try {
            return coleccion.updateOne(Filters.eq("_id", usuario.getId()), Updates.combine(Updates.set("nombre", documento.get("nombre")), Updates.set("correo", documento.get("correo")), Updates.set("telefono", documento.get("telefono")), Updates.set("passwordHash", documento.get("passwordHash")), Updates.set("fechaNacimiento", documento.get("fechaNacimiento")), Updates.set("tipoUsuario", documento.get("tipoUsuario")), Updates.set("activo", documento.get("activo")))).getMatchedCount() > 0;
        } catch (MongoWriteException e) {
            if (e.getError().getCode() == 11000) {
                throw new DatosDuplicadosException("El correo ya pertenece a otro usuario.");
            }

            throw e;
        }
    }

    /**
     * Elimina lógicamente un usuario marcándolo como inactivo
     * activo = false el documento no se borra de la base de datos.
     *
     * @param id identificador del usuario a eliminar.
     * @return true si se encontró el usuario, false si no
     * existe.
     */
    @Override
    public boolean eliminar(String id) {
        return coleccion.updateOne(Filters.eq("_id", id), Updates.set("activo", false)).getMatchedCount() > 0;
    }
}
