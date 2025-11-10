package mysql;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import bean.BeanTecnico;
import util.SqlDBConn;

/**
 * Clase SQL para operaciones CRUD de Técnicos Veterinarios
 * Veterinaria PetSalud
 */
public class Sql_Tecnico {
    
    /**
     * Listar todos los técnicos
     */
    public List<BeanTecnico> listarTodos() {
        List<BeanTecnico> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "SELECT * FROM tecnicos_veterinarios ORDER BY apellidos, nombres";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                BeanTecnico tec = mapearTecnico(rs);
                lista.add(tec);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SqlDBConn.closeResources(conn, ps, rs);
        }
        return lista;
    }
    
    /**
     * Listar solo técnicos activos
     */
    public List<BeanTecnico> listarActivos() {
        List<BeanTecnico> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "SELECT * FROM tecnicos_veterinarios WHERE activo = 1 ORDER BY apellidos, nombres";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                BeanTecnico tec = mapearTecnico(rs);
                lista.add(tec);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SqlDBConn.closeResources(conn, ps, rs);
        }
        return lista;
    }
    
    /**
     * Buscar técnico por ID
     */
    public BeanTecnico buscarPorId(int id) {
        BeanTecnico tec = null;
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "SELECT * FROM tecnicos_veterinarios WHERE id_tecnico = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            
            if (rs.next()) {
                tec = mapearTecnico(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SqlDBConn.closeResources(conn, ps, rs);
        }
        return tec;
    }
    
    /**
     * Agregar nuevo técnico
     */
    public boolean agregar(BeanTecnico tec) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "INSERT INTO tecnicos_veterinarios (nombres, apellidos, especialidad, telefono, email, certificacion, activo) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setString(1, tec.getNombres());
            ps.setString(2, tec.getApellidos());
            ps.setString(3, tec.getEspecialidad());
            ps.setString(4, tec.getTelefono());
            ps.setString(5, tec.getEmail());
            ps.setString(6, tec.getCertificacion());
            ps.setBoolean(7, tec.isActivo());
            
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
     * Actualizar técnico
     */
    public boolean actualizar(BeanTecnico tec) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "UPDATE tecnicos_veterinarios SET nombres=?, apellidos=?, especialidad=?, telefono=?, email=?, certificacion=?, activo=? " +
                        "WHERE id_tecnico=?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, tec.getNombres());
            ps.setString(2, tec.getApellidos());
            ps.setString(3, tec.getEspecialidad());
            ps.setString(4, tec.getTelefono());
            ps.setString(5, tec.getEmail());
            ps.setString(6, tec.getCertificacion());
            ps.setBoolean(7, tec.isActivo());
            ps.setInt(8, tec.getIdTecnico());
            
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
     * Eliminar técnico
     */
    public boolean eliminar(int id) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "DELETE FROM tecnicos_veterinarios WHERE id_tecnico = ?";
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
     * Mapear ResultSet a BeanTecnico
     */
    private BeanTecnico mapearTecnico(ResultSet rs) throws SQLException {
        BeanTecnico tec = new BeanTecnico();
        tec.setIdTecnico(rs.getInt("id_tecnico"));
        tec.setNombres(rs.getString("nombres"));
        tec.setApellidos(rs.getString("apellidos"));
        tec.setEspecialidad(rs.getString("especialidad"));
        tec.setTelefono(rs.getString("telefono"));
        tec.setEmail(rs.getString("email"));
        tec.setCertificacion(rs.getString("certificacion"));
        tec.setActivo(rs.getBoolean("activo"));
        return tec;
    }
}