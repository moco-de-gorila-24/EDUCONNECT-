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

    public static MongoClient obtenerCliente() {
        if (cliente == null) {
            cliente = MongoClients.create(URI);
        }
        return cliente;
    }

    public static MongoDatabase obtenerBaseDatos() {
        return obtenerCliente().getDatabase(NOMBRE_BD);
    }

    public static boolean probarConexion() {
        try {
            Document respuesta = obtenerBaseDatos().runCommand(new Document("ping", 1));
            return respuesta.getDouble("ok") == 1.0 || respuesta.getInteger("ok", 0) == 1;
        } catch (Exception e) {
            System.err.println("Error de conexión con MongoDB: " + e.getMessage());
            return false;
        }
    }

    public static boolean cerrarConexion() {
        if (cliente != null) {
            cliente.close();
            cliente = null;
            return true;
        }
        return false;
    }
}
