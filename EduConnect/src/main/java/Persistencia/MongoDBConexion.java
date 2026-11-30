/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Persistencia;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

/**
 *
 * @author Jorge
 */
public class MongoDBConexion {
    private static final String URI = "mongodb://localhost:27017";
    private static final String NOMBRE_BD = "educonnect";
    private static MongoClient cliente;

    /**
     * Obtiene el cliente de MongoDB. Si aún no existe, lo crea usando la URI
     * configurada; en las siguientes llamadas reutiliza el mismo cliente.
     *
     * @return cliente de MongoDB compartido.
     */
    public static MongoClient obtenerCliente() {
        if (cliente == null) {
            cliente = MongoClients.create(URI);
        }
        return cliente;
    }

    /**
     * Obtiene la base de datos "educonnect" a partir del cliente compartido.
     *
     * @return base de datos de la aplicación.
     */
    public static MongoDatabase obtenerBaseDatos() {
        return obtenerCliente().getDatabase(NOMBRE_BD);
    }

    /**
     * Prueba la conexión enviando un comando {@code ping} a la base de datos.
     * Si ocurre un error, lo muestra en la salida de errores.
     *
     * @return {@code true} si el servidor respondió correctamente; {@code false}
     * si no fue posible conectarse.
     */
    public static boolean probarConexion() {
        try {
            Document respuesta = obtenerBaseDatos().runCommand(new Document("ping", 1));
            return respuesta.getDouble("ok") == 1.0 || respuesta.getInteger("ok", 0) == 1;
        } catch (Exception e) {
            System.err.println("Error de conexión con MongoDB: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cierra el cliente de MongoDB y libera el recurso, de modo que la
     * siguiente llamada a {@link #obtenerCliente()} cree uno nuevo.
     *
     * @return {@code true} si había una conexión abierta y se cerró;
     * {@code false} si no había ninguna.
     */
    public static boolean cerrarConexion() {
        if (cliente != null) {
            cliente.close();
            cliente = null;
            return true;
        }
        return false;
    }
}
