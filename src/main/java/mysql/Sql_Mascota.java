package mysql;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import bean.BeanMascota;
import util.SqlDBConn;

/**
 * Clase SQL para operaciones CRUD de Mascotas
 * Veterinaria PetSalud
 */
public class Sql_Mascota {
    
    /**
     * Listar todas las mascotas con información del dueño
     */
    public List<BeanMascota> listarTodas() {
        List<BeanMascota> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            System.out.println("⏳ Iniciando listarTodas() de mascotas...");
            conn = SqlDBConn.getConnection();
            System.out.println("✅ Conexión obtenida: " + (conn != null ? "OK" : "NULL"));
            
            String sql = "SELECT m.*, CONCAT(d.nombres, ' ', d.apellidos) as nombre_dueno, d.dni as dni_dueno " +
                        "FROM mascotas m " +
                        "LEFT JOIN duenos d ON m.dni_dueno = d.dni " +
                        "ORDER BY m.id_mascota DESC";
            System.out.println("🔍 SQL: " + sql);
            
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            System.out.println("✅ Query ejecutado");
            
            int contador = 0;
            while (rs.next()) {
                contador++;
                BeanMascota mascota = new BeanMascota();
                mascota.setIdMascota(rs.getInt("id_mascota"));
                mascota.setNombre(rs.getString("nombre"));
                mascota.setEspecie(rs.getString("especie"));
                mascota.setRaza(rs.getString("raza"));
                mascota.setEdad(rs.getInt("edad"));
                mascota.setSexo(rs.getString("sexo"));
                mascota.setPeso(rs.getDouble("peso"));
                mascota.setColor(rs.getString("color"));
                mascota.setDniDueno(rs.getString("dni_dueno"));
                mascota.setNombreDueno(rs.getString("nombre_dueno"));
                lista.add(mascota);
                System.out.println("  ✅ Mascota #" + contador + ": " + mascota.getNombre() + " (ID: " + mascota.getIdMascota() + ")");
            }
            System.out.println("✅ Total mascotas encontradas: " + lista.size());
        } catch (SQLException e) {
            System.err.println("❌ Error SQL al listar mascotas: " + e.getMessage());
            System.err.println("   SQLState: " + e.getSQLState());
            System.err.println("   ErrorCode: " + e.getErrorCode());
            e.printStackTrace();
        } finally {
            SqlDBConn.closeResources(conn, ps, rs);
        }
        return lista;
    }
    
    /**
     * Buscar mascota por ID
     */
    public BeanMascota buscarPorId(int id) {
        BeanMascota mascota = null;
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "SELECT m.*, CONCAT(d.nombres, ' ', d.apellidos) as nombre_dueno, d.dni as dni_dueno " +
                        "FROM mascotas m " +
                        "INNER JOIN duenos d ON m.dni_dueno = d.dni " +
                        "WHERE m.id_mascota = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            
            if (rs.next()) {
                mascota = mapearMascota(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SqlDBConn.closeResources(conn, ps, rs);
        }
        return mascota;
    }
    
    /**
     * BÚSQUEDA AJAX 2: Buscar mascotas por nombre (parcial)
     */
    public List<BeanMascota> buscarPorNombre(String nombre) {
        List<BeanMascota> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            System.out.println("⏳ Buscando mascotas por nombre: '" + nombre + "'");
            conn = SqlDBConn.getConnection();
            System.out.println("✅ Conexión obtenida: " + (conn != null ? "OK" : "NULL"));
            
            String sql = "SELECT m.*, CONCAT(d.nombres, ' ', d.apellidos) as nombre_dueno, d.dni as dni_dueno " +
                        "FROM mascotas m " +
                        "LEFT JOIN duenos d ON m.dni_dueno = d.dni " +
                        "WHERE m.nombre LIKE ? " +
                        "ORDER BY m.nombre";
            System.out.println("🔍 SQL: " + sql);
            System.out.println("🔍 Parámetro: %" + nombre + "%");
            
            ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + nombre + "%");
            rs = ps.executeQuery();
            System.out.println("✅ Query ejecutado");
            
            int contador = 0;
            while (rs.next()) {
                contador++;
                BeanMascota mascota = mapearMascota(rs);
                lista.add(mascota);
                System.out.println("  ✅ Mascota #" + contador + ": " + mascota.getNombre() + " (" + mascota.getEspecie() + ")");
            }
            System.out.println("✅ Total mascotas encontradas: " + lista.size());
        } catch (Exception e) {
            System.err.println("❌ Error al buscar mascotas por nombre: " + e.getMessage());
            e.printStackTrace();
        } finally {
            SqlDBConn.closeResources(conn, ps, rs);
        }
        return lista;
    }
    
    /**
     * Buscar mascotas por especie
     */
    public List<BeanMascota> buscarPorEspecie(String especie) {
        List<BeanMascota> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "SELECT m.*, CONCAT(d.nombres, ' ', d.apellidos) as nombre_dueno, d.dni as dni_dueno " +
                        "FROM mascotas m " +
                        "INNER JOIN duenos d ON m.dni_dueno = d.dni " +
                        "WHERE m.especie = ? " +
                        "ORDER BY m.nombre";
            ps = conn.prepareStatement(sql);
            ps.setString(1, especie);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                BeanMascota mascota = mapearMascota(rs);
                lista.add(mascota);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SqlDBConn.closeResources(conn, ps, rs);
        }
        return lista;
    }
    
    /**
     * Buscar mascotas por dueño
     */
    public List<BeanMascota> buscarPorDueno(int idDueno) {
        List<BeanMascota> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "SELECT m.*, CONCAT(d.nombres, ' ', d.apellidos) as nombre_dueno, d.dni as dni_dueno " +
                        "FROM mascotas m " +
                        "INNER JOIN duenos d ON m.dni_dueno = d.dni " +
                        "WHERE d.id_dueno = ? " +
                        "ORDER BY m.nombre";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, idDueno);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                BeanMascota mascota = mapearMascota(rs);
                lista.add(mascota);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SqlDBConn.closeResources(conn, ps, rs);
        }
        return lista;
    }
    
    /**
     * Agregar nueva mascota
     */
    public boolean agregar(BeanMascota mascota) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "INSERT INTO mascotas (nombre, especie, raza, edad, sexo, peso, color, dni_dueno) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setString(1, mascota.getNombre());
            ps.setString(2, mascota.getEspecie());
            ps.setString(3, mascota.getRaza());
            ps.setInt(4, mascota.getEdad());
            ps.setString(5, mascota.getSexo());
            ps.setDouble(6, mascota.getPeso());
            ps.setString(7, mascota.getColor());
            ps.setString(8, mascota.getDniDueno());
            
            System.out.println("⏳ Ejecutando INSERT para mascota: " + mascota.getNombre() + " (Dueño ID: " + mascota.getDniDueno() + ")");
            int filas = ps.executeUpdate();
            System.out.println("✅ Filas insertadas: " + filas);
            return filas > 0;
        } catch (Exception e) {
            System.err.println("❌ Error al insertar mascota en BD:");
            System.err.println("   Nombre: " + mascota.getNombre());
            System.err.println("   Especie: " + mascota.getEspecie());
            System.err.println("   ID Dueño: " + mascota.getDniDueno());
            System.err.println("   Error: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            SqlDBConn.closeResources(conn, ps, null);
        }
    }
    
    /**
     * Actualizar mascota existente
     */
    public boolean actualizar(BeanMascota mascota) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "UPDATE mascotas SET nombre=?, especie=?, raza=?, edad=?, sexo=?, peso=?, color=?, dni_dueno=? " +
                        "WHERE id_mascota=?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, mascota.getNombre());
            ps.setString(2, mascota.getEspecie());
            ps.setString(3, mascota.getRaza());
            ps.setInt(4, mascota.getEdad());
            ps.setString(5, mascota.getSexo());
            ps.setDouble(6, mascota.getPeso());
            ps.setString(7, mascota.getColor());
            ps.setString(8, mascota.getDniDueno());
            ps.setInt(9, mascota.getIdMascota());
            
            int filas = ps.executeUpdate();
            return filas > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            SqlDBConn.closeResources(conn, ps, null);
        }
    }
    
    /**
     * Eliminar mascota
     */
    public boolean eliminar(int id) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "DELETE FROM mascotas WHERE id_mascota = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            
            int filas = ps.executeUpdate();
            return filas > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            SqlDBConn.closeResources(conn, ps, null);
        }
    }
    
    /**
     * Mapear ResultSet a BeanMascota
     */
    private BeanMascota mapearMascota(ResultSet rs) throws SQLException {
        BeanMascota mascota = new BeanMascota();
        mascota.setIdMascota(rs.getInt("id_mascota"));
        mascota.setNombre(rs.getString("nombre"));
        mascota.setEspecie(rs.getString("especie"));
        mascota.setRaza(rs.getString("raza"));
        mascota.setEdad(rs.getInt("edad"));
        mascota.setSexo(rs.getString("sexo"));
        mascota.setPeso(rs.getDouble("peso"));
        mascota.setColor(rs.getString("color"));
        mascota.setDniDueno(rs.getString("dni_dueno"));
        mascota.setNombreDueno(rs.getString("nombre_dueno"));
        return mascota;
    }
}