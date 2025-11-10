package mysql;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import bean.BeanVeterinario;
import util.SqlDBConn;

/**
 * Clase SQL para operaciones CRUD de Veterinarios
 * Veterinaria PetSalud
 */
public class Sql_Veterinario {
    
    /**
     * Listar todos los veterinarios
     */
    public List<BeanVeterinario> listarTodos() {
        List<BeanVeterinario> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "SELECT * FROM veterinarios ORDER BY apellidos, nombres";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                BeanVeterinario vet = mapearVeterinario(rs);
                lista.add(vet);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SqlDBConn.closeResources(conn, ps, rs);
        }
        return lista;
    }
    
    /**
     * Listar solo veterinarios activos
     */
    public List<BeanVeterinario> listarActivos() {
        List<BeanVeterinario> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "SELECT * FROM veterinarios WHERE activo = 1 ORDER BY apellidos, nombres";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                BeanVeterinario vet = mapearVeterinario(rs);
                lista.add(vet);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SqlDBConn.closeResources(conn, ps, rs);
        }
        return lista;
    }
    
    /**
     * Buscar veterinario por ID
     */
    public BeanVeterinario buscarPorId(int id) {
        BeanVeterinario vet = null;
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "SELECT * FROM veterinarios WHERE id_veterinario = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            
            if (rs.next()) {
                vet = mapearVeterinario(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SqlDBConn.closeResources(conn, ps, rs);
        }
        return vet;
    }
    
    /**
     * Buscar veterinarios por especialidad
     */
    public List<BeanVeterinario> buscarPorEspecialidad(String especialidad) {
        List<BeanVeterinario> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "SELECT * FROM veterinarios WHERE especialidad LIKE ? ORDER BY apellidos";
            ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + especialidad + "%");
            rs = ps.executeQuery();
            
            while (rs.next()) {
                BeanVeterinario vet = mapearVeterinario(rs);
                lista.add(vet);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SqlDBConn.closeResources(conn, ps, rs);
        }
        return lista;
    }
    
    /**
     * Agregar nuevo veterinario
     */
    public boolean agregar(BeanVeterinario vet) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "INSERT INTO veterinarios (nombres, apellidos, especialidad, telefono, email, colegiatura, activo) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setString(1, vet.getNombres());
            ps.setString(2, vet.getApellidos());
            ps.setString(3, vet.getEspecialidad());
            ps.setString(4, vet.getTelefono());
            ps.setString(5, vet.getEmail());
            ps.setString(6, vet.getColegiatura());
            ps.setBoolean(7, vet.isActivo());
            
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
     * Actualizar veterinario
     */
    public boolean actualizar(BeanVeterinario vet) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "UPDATE veterinarios SET nombres=?, apellidos=?, especialidad=?, telefono=?, email=?, colegiatura=?, activo=? " +
                        "WHERE id_veterinario=?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, vet.getNombres());
            ps.setString(2, vet.getApellidos());
            ps.setString(3, vet.getEspecialidad());
            ps.setString(4, vet.getTelefono());
            ps.setString(5, vet.getEmail());
            ps.setString(6, vet.getColegiatura());
            ps.setBoolean(7, vet.isActivo());
            ps.setInt(8, vet.getIdVeterinario());
            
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
     * Eliminar veterinario
     */
    public boolean eliminar(int id) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "DELETE FROM veterinarios WHERE id_veterinario = ?";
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
     * Mapear ResultSet a BeanVeterinario
     */
    private BeanVeterinario mapearVeterinario(ResultSet rs) throws SQLException {
        BeanVeterinario vet = new BeanVeterinario();
        vet.setIdVeterinario(rs.getInt("id_veterinario"));
        vet.setNombres(rs.getString("nombres"));
        vet.setApellidos(rs.getString("apellidos"));
        vet.setEspecialidad(rs.getString("especialidad"));
        vet.setTelefono(rs.getString("telefono"));
        vet.setEmail(rs.getString("email"));
        vet.setColegiatura(rs.getString("colegiatura"));
        vet.setActivo(rs.getBoolean("activo"));
        return vet;
    }
}