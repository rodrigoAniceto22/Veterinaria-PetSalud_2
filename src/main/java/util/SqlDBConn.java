package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Clase de utilidad para la conexión a MySQL
 * Veterinaria PetSalud
 * 
 * Patrón Singleton para gestionar la conexión a la base de datos
 */
public class SqlDBConn {
    
    // Configuración de la base de datos
    private static final String DB_URL = "jdbc:mysql://localhost:3308/veterinaria_petsalud_2";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";
    private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";
    
    // Parámetros adicionales para MySQL 8+
    private static final String DB_PARAMS = "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    
    /**
     * Cargar el driver de MySQL
     */
    static {
        try {
            Class.forName(DB_DRIVER);
            System.out.println("✅ Driver MySQL cargado correctamente");
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Error al cargar el driver MySQL");
            e.printStackTrace();
        }
    }
    
    /**
     * Obtener conexión a la base de datos
     * @return Connection objeto de conexión
     * @throws SQLException si hay error de conexión
     */
    public static Connection getConnection() throws SQLException {
        try {
            String urlCompleta = DB_URL + DB_PARAMS;
            Connection conn = DriverManager.getConnection(urlCompleta, DB_USER, DB_PASSWORD);
            
            if (conn != null && !conn.isClosed()) {
                System.out.println("✅ Conexión exitosa a la BD: veterinaria_petsalud");
            }
            
            return conn;
        } catch (SQLException e) {
            System.err.println("❌ Error al conectar con la base de datos");
            System.err.println("   URL: " + DB_URL);
            System.err.println("   Usuario: " + DB_USER);
            throw e;
        }
    }
    
    /**
     * Cerrar recursos de BD (Connection, PreparedStatement, ResultSet)
     * Método seguro que no lanza excepciones
     * 
     * @param conn Connection a cerrar
     * @param ps PreparedStatement a cerrar
     * @param rs ResultSet a cerrar
     */
    public static void closeResources(Connection conn, PreparedStatement ps, ResultSet rs) {
        try {
            if (rs != null && !rs.isClosed()) {
                rs.close();
                System.out.println("ResultSet cerrado");
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar ResultSet: " + e.getMessage());
        }
        
        try {
            if (ps != null && !ps.isClosed()) {
                ps.close();
                System.out.println("PreparedStatement cerrado");
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar PreparedStatement: " + e.getMessage());
        }
        
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
                System.out.println("✅ Conexión cerrada correctamente");
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar Connection: " + e.getMessage());
        }
    }
    
    /**
     * Cerrar solo Connection y PreparedStatement
     */
    public static void closeResources(Connection conn, PreparedStatement ps) {
        closeResources(conn, ps, null);
    }
    
    /**
     * Cerrar solo Connection
     */
    public static void closeResources(Connection conn) {
        closeResources(conn, null, null);
    }
    
    /**
     * Probar la conexión a la base de datos
     * @return true si la conexión es exitosa, false en caso contrario
     */
    public static boolean testConnection() {
        Connection conn = null;
        try {
            conn = getConnection();
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println("❌ Test de conexión fallido");
            e.printStackTrace();
            return false;
        } finally {
            closeResources(conn);
        }
    }
    
    /**
     * Main para probar la conexión
     */
    public static void main(String[] args) {
        System.out.println("=== TEST DE CONEXIÓN - VETERINARIA PETSALUD ===\n");
        
        if (testConnection()) {
            System.out.println("\n✅ ¡Conexión exitosa!");
            System.out.println("   La base de datos está lista para usar.");
        } else {
            System.out.println("\n❌ Error de conexión");
            System.out.println("   Verifica:");
            System.out.println("   1. Que MySQL esté corriendo");
            System.out.println("   2. Que la BD 'veterinaria_petsalud' exista");
            System.out.println("   3. Usuario: " + DB_USER);
            System.out.println("   4. Que el driver mysql-connector esté en el classpath");
        }
    }
}