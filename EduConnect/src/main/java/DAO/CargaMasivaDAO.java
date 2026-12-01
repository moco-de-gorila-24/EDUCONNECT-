/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Persistencia.MongoDBConexion;
import Utilidades.PasswordUtil;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import org.bson.Document;
import org.bson.conversions.Bson;

public class CargaMasivaDAO {

    private final MongoCollection<Document> usuarios;
    private final MongoCollection<Document> cursos;
    private final MongoCollection<Document> actividades;
    private final MongoCollection<Document> inscripciones;
    private final MongoCollection<Document> entregas;
    private final MongoCollection<Document> calificaciones;

    /**
     * Constructor que obtiene de la base de datos MongoDB las colecciones
     * utilizadas en la carga de datos de demostración: usuarios, cursos,
     * actividades, inscripciones, entregas y calificaciones.
     */
    public CargaMasivaDAO() {
        var bd = MongoDBConexion.obtenerBaseDatos();
        usuarios = bd.getCollection("usuarios");
        cursos = bd.getCollection("cursos");
        actividades = bd.getCollection("actividades");
        inscripciones = bd.getCollection("inscripciones");
        entregas = bd.getCollection("entregas");
        calificaciones = bd.getCollection("calificaciones");
    }

    /**
     * Carga todos los datos de demostración en orden para mantener sus referencias.
     * @return cantidad de documentos nuevos insertados
     */
    public int insertarDatosPrueba() {
        int insertados = insertarUsuarios();

        validarRol("marting@gmail.com", "PROFESOR");
        validarRol("mayegv@gmail.com", "PROFESOR");
        validarRol("aduarte@gmail.com", "ESTUDIANTE");
        validarRol("loncho@gmail.com", "ESTUDIANTE");
        validarRol("yorshurbina@gmail.com", "ESTUDIANTE");
        validarRol("mario@gmail.com", "ESTUDIANTE");

        insertados += insertarCursos();
        insertados += insertarActividades();
        insertados += insertarInscripciones();
        insertados += insertarEntregas();
        insertados += insertarCalificaciones();

        return insertados;
    }

    /**
     * Inserta los usuarios de demostración (dos profesores y cuatro
     * estudiantes) con la misma contraseña, almacenada como hash. Se omiten
     * los usuarios cuyo correo ya existe.
     *
     * @return cantidad de usuarios nuevos insertados.
     */
    private int insertarUsuarios() {
        List<Document> documentos = new ArrayList<>();
        String hash = PasswordUtil.hash("contrasenia");

        documentos.add(crearUsuario("marting@gmail.com", "Martin Gildardo", "5551112222", hash, "2000-04-12", "PROFESOR"));
        documentos.add(crearUsuario("mayegv@gmail.com", "Maria de los Angeles", "5553334444", hash, "2000-09-20", "PROFESOR"));
        documentos.add(crearUsuario("aduarte@gmail.com", "Andres Duarte", "5555551111", hash, "2005-09-03", "ESTUDIANTE"));
        documentos.add(crearUsuario("loncho@gmail.com", "Luis Ortiz", "5555552222", hash, "2006-07-08", "ESTUDIANTE"));
        documentos.add(crearUsuario("yorshurbina@gmail.com", "Jorge Urbina", "5555553333", hash, "2005-03-25", "ESTUDIANTE"));
        documentos.add(crearUsuario("mario@gmail.com", "Mario Lopez", "5555554444", hash, "2003-11-10", "ESTUDIANTE"));

        return insertarNuevos(usuarios, documentos, "correo");
    }

    /**
     * Construye el documento de un usuario con un identificador determinista
     * basado en su correo, estado activo y fecha de registro actual.
     *
     * @param correo correo electrónico del usuario.
     * @param nombre nombre completo del usuario.
     * @param telefono teléfono del usuario.
     * @param hash hash de la contraseña del usuario.
     * @param nacimiento fecha de nacimiento en formato ISO (yyyy-MM-dd).
     * @param tipo tipo de usuario (por ejemplo, "PROFESOR" o "ESTUDIANTE").
     * @return documento del usuario listo para insertarse.
     */
    private Document crearUsuario(
            String correo,
            String nombre,
            String telefono,
            String hash,
            String nacimiento,
            String tipo) {

        Date fechaNacimiento = Date.from(
                LocalDate.parse(nacimiento)
                        .atStartOfDay()
                        .toInstant(ZoneOffset.UTC));

        return new Document("_id", idDemo("usuario:" + correo))
                .append("nombre", nombre)
                .append("correo", correo)
                .append("telefono", telefono)
                .append("passwordHash", hash)
                .append("fechaNacimiento", fechaNacimiento)
                .append("tipoUsuario", tipo)
                .append("activo", true)
                .append("fechaRegistro", new Date());
    }

    /**
     * Inserta los cursos de demostración (dos por cada profesor). Se omiten
     * los cursos que ya existen con el mismo nombre, profesor y periodo
     * escolar.
     *
     * @return cantidad de cursos nuevos insertados.
     */
    private int insertarCursos() {
        List<Document> documentos = new ArrayList<>();

        documentos.add(crearCurso("Programación Java", "Introducción a Java y programación orientada a objetos", "Tecnologías", "Verano 2026", "marting@gmail.com"));
        documentos.add(crearCurso("Bases de datos", "Diseño y administración de bases de datos", "Tecnologías", "Verano 2026", "marting@gmail.com"));
        documentos.add(crearCurso("Métodos numéricos", "Análisis y resolución de métodos numéricos", "Matemáticas", "Verano 2026", "mayegv@gmail.com"));
        documentos.add(crearCurso("Diseño de Software", "Diseño e implementación de aplicaciones", "Tecnologías", "Verano 2026", "mayegv@gmail.com"));

        return insertarNuevos(cursos, documentos, "nombre", "profesorId", "periodoEscolar");
    }

    /**
     * Construye el documento de un curso con un identificador determinista
     * basado en su nombre, profesor y periodo, estado activo y fecha de
     * creación actual.
     *
     * @param nombre nombre del curso.
     * @param descripcion descripción del curso.
     * @param area área académica a la que pertenece.
     * @param periodo periodo escolar del curso.
     * @param profesorCorreo correo del profesor que imparte el curso.
     * @return documento del curso listo para insertarse.
     */
    private Document crearCurso(
            String nombre,
            String descripcion,
            String area,
            String periodo,
            String profesorCorreo) {

        return new Document("_id", idDemo("curso:" + nombre + ":" + profesorCorreo + ":" + periodo))
                .append("nombre", nombre)
                .append("descripcion", descripcion)
                .append("areaAcademica", area)
                .append("periodoEscolar", periodo)
                .append("profesorId", profesorCorreo)
                .append("activo", true)
                .append("fechaCreacion", new Date());
    }

    /**
     * Inserta las actividades de demostración (dos por cada uno de los cuatro
     * cursos). Se omiten las actividades que ya existen con el mismo curso y
     * título.
     *
     * @return cantidad de actividades nuevas insertadas.
     */
    private int insertarActividades() {
        List<Document> documentos = new ArrayList<>();

        documentos.add(crearActividad(1, "Tarea de Java", "Ejercicios de programación"));
        documentos.add(crearActividad(1, "Proyecto Java", "Proyecto final del curso"));
        documentos.add(crearActividad(2, "Modelo ER", "Diseño de una base de datos"));
        documentos.add(crearActividad(2, "Consultas MongoDB", "Ejercicios de consultas"));
        documentos.add(crearActividad(3, "Ejercicios numéricos", "Problemas numericos"));
        documentos.add(crearActividad(3, "Proyecto matemático", "Aplicación de métodos numéricos"));
        documentos.add(crearActividad(4, "Diseño de aplicación", "Propuesta de diseño"));
        documentos.add(crearActividad(4, "Prototipo", "Prototipo funcional"));

        return insertarNuevos(actividades, documentos, "cursoId", "titulo");
    }

    /**
     * Construye el documento de una actividad asociada a un curso de
     * demostración. La fecha de publicación es la actual, la fecha límite es
     * 14 días después y la puntuación máxima es 100.
     *
     * @param numeroCurso número del curso de demostración (1 a 4).
     * @param titulo título de la actividad.
     * @param descripcion descripción de la actividad.
     * @return documento de la actividad listo para insertarse.
     */
    private Document crearActividad(int numeroCurso, String titulo, String descripcion) {
        String cursoId = idCurso(numeroCurso);

        return new Document("_id", idDemo("actividad:" + cursoId + ":" + titulo))
                .append("cursoId", cursoId)
                .append("titulo", titulo)
                .append("descripcion", descripcion)
                .append("fechaPublicacion", LocalDate.now().toString())
                .append("fechaLimite", LocalDate.now().plusDays(14).toString())
                .append("puntuacionMaxima", 100.0)
                .append("activo", true);
    }

    /**
     * Inscribe a los cuatro estudiantes de demostración en los cuatro cursos.
     * Se omiten las inscripciones que ya existen para el mismo estudiante y
     * curso.
     *
     * @return cantidad de inscripciones nuevas insertadas.
     */
    private int insertarInscripciones() {
        List<Document> documentos = new ArrayList<>();
        String[] alumnos = {
            "aduarte@gmail.com",
            "loncho@gmail.com",
            "yorshurbina@gmail.com",
            "mario@gmail.com"
        };

        for (int numeroCurso = 1; numeroCurso <= 4; numeroCurso++) {
            for (String correoAlumno : alumnos) {
                String cursoId = idCurso(numeroCurso);

                documentos.add(new Document(
                        "_id", idDemo("inscripcion:" + correoAlumno + ":" + cursoId))
                        .append("estudianteId", correoAlumno)
                        .append("cursoId", cursoId)
                        .append("fechaInscripcion", new Date())
                        .append("activo", true));
            }
        }

        return insertarNuevos(inscripciones, documentos, "estudianteId", "cursoId");
    }

    /**
     * Crea una entrega de tipo URL por cada estudiante de demostración en cada
     * una de las ocho actividades. Se omiten las entregas que ya existen para
     * la misma actividad y estudiante.
     *
     * @return cantidad de entregas nuevas insertadas.
     */
    private int insertarEntregas() {
        List<Document> documentos = new ArrayList<>();
        String[] alumnos = {
            "aduarte@gmail.com",
            "loncho@gmail.com",
            "yorshurbina@gmail.com",
            "mario@gmail.com"
        };

        for (int numeroActividad = 1; numeroActividad <= 8; numeroActividad++) {
            String actividadId = idActividad(numeroActividad);

            for (String correoAlumno : alumnos) {
                documentos.add(new Document(
                        "_id", idDemo("entrega:" + actividadId + ":" + correoAlumno))
                        .append("actividadId", actividadId)
                        .append("correoEstudiante", correoAlumno)
                        .append("tipo", "URL")
                        .append("contenido", "https://ejemploActividad.com/entrega/" + numeroActividad)
                        .append("fechaHoraEntrega", new Date())
                        .append("activo", true));
            }
        }

        return insertarNuevos(entregas, documentos, "actividadId", "correoEstudiante");
    }

    /**
     * Crea una calificación de 85 con la observación "Buen trabajo." para cada
     * entrega de demostración. Se omiten las calificaciones de entregas que ya
     * tienen una.
     *
     * @return cantidad de calificaciones nuevas insertadas.
     */
    private int insertarCalificaciones() {
        List<Document> documentos = new ArrayList<>();
        String[] alumnos = {
            "aduarte@gmail.com",
            "loncho@gmail.com",
            "yorshurbina@gmail.com",
            "mario@gmail.com"
        };

        for (int numeroActividad = 1; numeroActividad <= 8; numeroActividad++) {
            String actividadId = idActividad(numeroActividad);

            for (String correoAlumno : alumnos) {
                String entregaId = idDemo("entrega:" + actividadId + ":" + correoAlumno);

                documentos.add(new Document(
                        "_id", idDemo("calificacion:" + entregaId))
                        .append("entregaId", entregaId)
                        .append("actividadId", actividadId)
                        .append("correoEstudiante", correoAlumno)
                        .append("calificacion", 95.0)
                        .append("observaciones", "Buen trabajo!!!")
                        .append("fechaCalificacion", new Date())
                        .append("activo", true));
            }
        }

        return insertarNuevos(calificaciones, documentos, "entregaId");
    }

    /**
     * Omite los documentos cuya clave natural ya existe en la colección e
     * inserta únicamente los nuevos
     *
     * @param coleccion colección en la que se insertarán los documentos.
     * @param documentos documentos candidatos a insertar.
     * @param camposClave campos que forman la clave natural para detectar
     * duplicados
     * @return cantidad de documentos nuevos insertados.
     */
    private int insertarNuevos(
            MongoCollection<Document> coleccion,
            List<Document> documentos,
            String... camposClave) {

        List<Document> nuevos = new ArrayList<>();

        for (Document documento : documentos) {
            List<Bson> condiciones = new ArrayList<>();

            for (String campo : camposClave) {
                condiciones.add(Filters.eq(campo, documento.get(campo)));
            }

            if (coleccion.find(Filters.and(condiciones)).first() == null) {
                nuevos.add(documento);
            }
        }

        if (!nuevos.isEmpty()) {
            coleccion.insertMany(nuevos);
        }

        return nuevos.size();
    }

    /**
     * Verifica que un usuario exista y tenga el rol esperado.
     *
     * @param correo correo del usuario a validar.
     * @param rolEsperado rol que debe tener el usuario (por ejemplo,
     * "PROFESOR" o "ESTUDIANTE").
     * @throws IllegalStateException si el usuario no existe o su rol no
     * coincide con el esperado.
     */
    private void validarRol(String correo, String rolEsperado) {
        Document usuario = usuarios.find(Filters.eq("correo", correo)).first();

        if (usuario == null || !rolEsperado.equals(usuario.getString("tipoUsuario"))) {
            throw new IllegalStateException(
                    "El usuario " + correo + " debe existir y tener el rol " + rolEsperado + ".");
        }
    }

    /**
     * Obtiene el identificador determinista de uno de los cursos de
     * demostración a partir de su número.
     *
     * @param numero número del curso (1 a 4).
     * @return identificador del curso, calculado igual que al insertarlo.
     */
    private String idCurso(int numero) {
        String[] cursosDemo = {
            "Programación Java:marting@gmail.com:Verano 2026",
            "Bases de datos:marting@gmail.com:Verano 2026",
            "Métodos numéricos:mayegv@gmail.com:Verano 2026",
            "Diseño de Software:mayegv@gmail.com:Verano 2026"
        };

        return idDemo("curso:" + cursosDemo[numero - 1]);
    }

    /**
     * Obtiene el identificador determinista de una de las actividades de
     * demostración a partir de su número. Cada curso tiene dos actividades,
     * por lo que el curso se deduce del número de la actividad.
     *
     * @param numero número de la actividad (1 a 8).
     * @return identificador de la actividad, calculado igual que al
     * insertarla.
     */
    private String idActividad(int numero) {
        String[] titulos = {
            "Tarea de Java",
            "Proyecto Java",
            "Modelo de datos",
            "Consultas MongoDB",
            "Ejercicios numéricos",
            "Proyecto matemático",
            "Diseño de aplicación",
            "Prototipo"
        };

        int numeroCurso = ((numero - 1) / 2) + 1;
        String cursoId = idCurso(numeroCurso);
        return idDemo("actividad:" + cursoId + ":" + titulos[numero - 1]);
    }

    /**
     * Genera un identificador UUID determinista (versión 3) a partir de una
     * clave, de modo que la misma clave siempre produzca el mismo
     * identificador y la carga pueda repetirse sin duplicar documentos.
     *
     * @param clave texto que identifica de forma única al documento.
     * @return identificador UUID en formato de cadena.
     */
    private String idDemo(String clave) {
        return UUID.nameUUIDFromBytes(
                ("educonnect-demo:" + clave).getBytes(StandardCharsets.UTF_8)
        ).toString();
    }
}