package mysql;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import bean.BeanDueno;
import util.SqlDBConn;

/**
 * Clase SQL para operaciones CRUD de Dueños
 * Veterinaria PetSalud
 */
public class Sql_Dueno {
    
    /**
     * Listar todos los dueños
     */
    public List<BeanDueno> listarTodos() {
        List<BeanDueno> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "SELECT * FROM duenos ORDER BY apellidos, nombres";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                BeanDueno dueno = new BeanDueno();
                dueno.setIdDueno(rs.getInt("id_dueno"));
                dueno.setDni(rs.getString("dni"));
                dueno.setNombres(rs.getString("nombres"));
                dueno.setApellidos(rs.getString("apellidos"));
                dueno.setTelefono(rs.getString("telefono"));
                dueno.setEmail(rs.getString("email"));
                dueno.setDireccion(rs.getString("direccion"));
                lista.add(dueno);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SqlDBConn.closeResources(conn, ps, rs);
        }
        return lista;
    }
    
    /**
     * Buscar dueño por ID
     */
    public BeanDueno buscarPorId(int id) {
        BeanDueno dueno = null;
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "SELECT * FROM duenos WHERE id_dueno = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            
            if (rs.next()) {
                dueno = new BeanDueno();
                dueno.setIdDueno(rs.getInt("id_dueno"));
                dueno.setDni(rs.getString("dni"));
                dueno.setNombres(rs.getString("nombres"));
                dueno.setApellidos(rs.getString("apellidos"));
                dueno.setTelefono(rs.getString("telefono"));
                dueno.setEmail(rs.getString("email"));
                dueno.setDireccion(rs.getString("direccion"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SqlDBConn.closeResources(conn, ps, rs);
        }
        return dueno;
    }
    
    /**
     * BÚSQUEDA AJAX 1: Buscar dueño por DNI
     */
    public BeanDueno buscarPorDNI(String dni) {
        BeanDueno dueno = null;
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "SELECT * FROM duenos WHERE dni = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, dni);
            rs = ps.executeQuery();
            
            if (rs.next()) {
                dueno = new BeanDueno();
                dueno.setIdDueno(rs.getInt("id_dueno"));
                dueno.setDni(rs.getString("dni"));
                dueno.setNombres(rs.getString("nombres"));
                dueno.setApellidos(rs.getString("apellidos"));
                dueno.setTelefono(rs.getString("telefono"));
                dueno.setEmail(rs.getString("email"));
                dueno.setDireccion(rs.getString("direccion"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SqlDBConn.closeResources(conn, ps, rs);
        }
        return dueno;
    }
    
    /**
     * Buscar dueños por nombre (parcial)
     */
    public List<BeanDueno> buscarPorNombre(String nombre) {
        List<BeanDueno> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "SELECT * FROM duenos WHERE CONCAT(nombres, ' ', apellidos) LIKE ? ORDER BY apellidos";
            ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + nombre + "%");
            rs = ps.executeQuery();
            
            while (rs.next()) {
                BeanDueno dueno = new BeanDueno();
                dueno.setIdDueno(rs.getInt("id_dueno"));
                dueno.setDni(rs.getString("dni"));
                dueno.setNombres(rs.getString("nombres"));
                dueno.setApellidos(rs.getString("apellidos"));
                dueno.setTelefono(rs.getString("telefono"));
                dueno.setEmail(rs.getString("email"));
                dueno.setDireccion(rs.getString("direccion"));
                lista.add(dueno);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SqlDBConn.closeResources(conn, ps, rs);
        }
        return lista;
    }
    
    /**
     * Agregar nuevo dueño
     */
    public boolean agregar(BeanDueno dueno) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "INSERT INTO duenos (dni, nombres, apellidos, telefono, email, direccion) VALUES (?, ?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setString(1, dueno.getDni());
            ps.setString(2, dueno.getNombres());
            ps.setString(3, dueno.getApellidos());
            ps.setString(4, dueno.getTelefono());
            ps.setString(5, dueno.getEmail());
            ps.setString(6, dueno.getDireccion());
            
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
     * Actualizar dueño existente
     */
    public boolean actualizar(BeanDueno dueno) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "UPDATE duenos SET dni=?, nombres=?, apellidos=?, telefono=?, email=?, direccion=? WHERE id_dueno=?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, dueno.getDni());
            ps.setString(2, dueno.getNombres());
            ps.setString(3, dueno.getApellidos());
            ps.setString(4, dueno.getTelefono());
            ps.setString(5, dueno.getEmail());
            ps.setString(6, dueno.getDireccion());
            ps.setInt(7, dueno.getIdDueno());
            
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
     * Eliminar dueño
     */
    public boolean eliminar(int id) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "DELETE FROM duenos WHERE id_dueno = ?";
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
     * Verificar si existe DNI (para validaciones)
     */
    public boolean existeDNI(String dni) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "SELECT COUNT(*) FROM duenos WHERE dni = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, dni);
            rs = ps.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SqlDBConn.closeResources(conn, ps, rs);
        }
        return false;
    }
}