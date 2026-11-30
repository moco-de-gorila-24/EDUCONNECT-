
const dbEdu = db.getSiblingDB("educonnect");

// Crear colecciones si todavía no existen
const colecciones = [
    "usuarios",
    "cursos",
    "inscripciones",
    "actividades",
    "entregas",
    "calificaciones"
];

colecciones.forEach(nombre => {
    if (!dbEdu.getCollectionNames().includes(nombre)) {
        dbEdu.createCollection(nombre);
    }
});


// Usuarios tienen un correo unico
dbEdu.usuarios.createIndex(
    { correo: 1 },
    { unique: true, name: "uq_usuario_correo" }
);

// Cursos tienen profesor
dbEdu.cursos.createIndex(
    { profesorId: 1, activo: 1 },
    { name: "ix_cursos_profesor_activo" }
);

// Inscripciones tienen un estudiante y un curso
dbEdu.inscripciones.createIndex(
    { estudianteId: 1, cursoId: 1 },
    { unique: true, name: "uq_inscripcion_estudiante_curso" }
);

// Actividades tienen un curso
dbEdu.actividades.createIndex(
    { cursoId: 1, activo: 1 },
    { name: "ix_actividades_curso" }
);

// Entregas tienen una actividad y un estudiante
dbEdu.entregas.createIndex(
    { actividadId: 1, correoEstudiante: 1 },
    { unique: true, name: "uq_entrega_actividad_estudiante" }
);

// Calificaciónes tienen una entrega
dbEdu.calificaciones.createIndex(
    { entregaId: 1 },
    { unique: true, name: "uq_calificacion_entrega" }
);

print("Base de datos EduConnect preparada.");
print("Colecciones e índices creados correctamente.");