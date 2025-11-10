package mysql;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import bean.BeanOrden;
import util.SqlDBConn;

/**
 * Clase SQL para operaciones CRUD de Órdenes Veterinarias
 * Veterinaria PetSalud
 */
public class Sql_Orden {
    
    /**
     * Listar todas las órdenes con información relacionada
     */
    public List<BeanOrden> listarTodas() {
        List<BeanOrden> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "SELECT o.*, " +
                        "m.nombre as nombre_mascota, m.especie as especie_mascota, " +
                        "CONCAT(v.nombres, ' ', v.apellidos) as nombre_veterinario, v.especialidad as especialidad_veterinario " +
                        "FROM ordenes_veterinarias o " +
                        "INNER JOIN mascotas m ON o.id_mascota = m.id_mascota " +
                        "INNER JOIN veterinarios v ON o.id_veterinario = v.id_veterinario " +
                        "ORDER BY o.fecha_orden DESC";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                BeanOrden orden = mapearOrden(rs);
                lista.add(orden);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SqlDBConn.closeResources(conn, ps, rs);
        }
        return lista;
    }
    
    /**
     * Buscar orden por ID
     */
    public BeanOrden buscarPorId(int id) {
        BeanOrden orden = null;
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "SELECT o.*, " +
                        "m.nombre as nombre_mascota, m.especie as especie_mascota, " +
                        "CONCAT(v.nombres, ' ', v.apellidos) as nombre_veterinario, v.especialidad as especialidad_veterinario " +
                        "FROM ordenes_veterinarias o " +
                        "INNER JOIN mascotas m ON o.id_mascota = m.id_mascota " +
                        "INNER JOIN veterinarios v ON o.id_veterinario = v.id_veterinario " +
                        "WHERE o.id_orden = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            
            if (rs.next()) {
                orden = mapearOrden(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SqlDBConn.closeResources(conn, ps, rs);
        }
        return orden;
    }
    
    /**
     * BÚSQUEDA AJAX 3: Buscar órdenes por estado
     */
    public List<BeanOrden> buscarPorEstado(String estado) {
        List<BeanOrden> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "SELECT o.*, " +
                        "m.nombre as nombre_mascota, m.especie as especie_mascota, " +
                        "CONCAT(v.nombres, ' ', v.apellidos) as nombre_veterinario, v.especialidad as especialidad_veterinario " +
                        "FROM ordenes_veterinarias o " +
                        "INNER JOIN mascotas m ON o.id_mascota = m.id_mascota " +
                        "INNER JOIN veterinarios v ON o.id_veterinario = v.id_veterinario " +
                        "WHERE o.estado = ? " +
                        "ORDER BY o.fecha_orden DESC";
            ps = conn.prepareStatement(sql);
            ps.setString(1, estado);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                BeanOrden orden = mapearOrden(rs);
                lista.add(orden);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SqlDBConn.closeResources(conn, ps, rs);
        }
        return lista;
    }
    
    /**
     * Buscar órdenes por mascota
     */
    public List<BeanOrden> buscarPorMascota(int idMascota) {
        List<BeanOrden> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "SELECT o.*, " +
                        "m.nombre as nombre_mascota, m.especie as especie_mascota, " +
                        "CONCAT(v.nombres, ' ', v.apellidos) as nombre_veterinario, v.especialidad as especialidad_veterinario " +
                        "FROM ordenes_veterinarias o " +
                        "INNER JOIN mascotas m ON o.id_mascota = m.id_mascota " +
                        "INNER JOIN veterinarios v ON o.id_veterinario = v.id_veterinario " +
                        "WHERE o.id_mascota = ? " +
                        "ORDER BY o.fecha_orden DESC";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, idMascota);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                BeanOrden orden = mapearOrden(rs);
                lista.add(orden);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SqlDBConn.closeResources(conn, ps, rs);
        }
        return lista;
    }
    
    /**
     * Buscar órdenes por veterinario
     */
    public List<BeanOrden> buscarPorVeterinario(int idVeterinario) {
        List<BeanOrden> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "SELECT o.*, " +
                        "m.nombre as nombre_mascota, m.especie as especie_mascota, " +
                        "CONCAT(v.nombres, ' ', v.apellidos) as nombre_veterinario, v.especialidad as especialidad_veterinario " +
                        "FROM ordenes_veterinarias o " +
                        "INNER JOIN mascotas m ON o.id_mascota = m.id_mascota " +
                        "INNER JOIN veterinarios v ON o.id_veterinario = v.id_veterinario " +
                        "WHERE o.id_veterinario = ? " +
                        "ORDER BY o.fecha_orden DESC";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, idVeterinario);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                BeanOrden orden = mapearOrden(rs);
                lista.add(orden);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SqlDBConn.closeResources(conn, ps, rs);
        }
        return lista;
    }
    
    /**
     * Agregar nueva orden
     */
    public boolean agregar(BeanOrden orden) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "INSERT INTO ordenes_veterinarias (fecha_orden, tipo_examen, prioridad, estado, observaciones, diagnostico_presuntivo, sintomas, id_mascota, id_veterinario) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setDate(1, new java.sql.Date(orden.getFechaOrden().getTime()));
            ps.setString(2, orden.getTipoExamen());
            ps.setString(3, orden.getPrioridad());
            ps.setString(4, orden.getEstado());
            ps.setString(5, orden.getObservaciones());
            ps.setString(6, orden.getDiagnosticoPresuntivo());
            ps.setString(7, orden.getSintomas());
            ps.setInt(8, orden.getIdMascota());
            ps.setInt(9, orden.getIdVeterinario());
            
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
     * Actualizar orden
     */
    public boolean actualizar(BeanOrden orden) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "UPDATE ordenes_veterinarias SET fecha_orden=?, tipo_examen=?, prioridad=?, estado=?, observaciones=?, diagnostico_presuntivo=?, sintomas=?, id_mascota=?, id_veterinario=? " +
                        "WHERE id_orden=?";
            ps = conn.prepareStatement(sql);
            ps.setDate(1, new java.sql.Date(orden.getFechaOrden().getTime()));
            ps.setString(2, orden.getTipoExamen());
            ps.setString(3, orden.getPrioridad());
            ps.setString(4, orden.getEstado());
            ps.setString(5, orden.getObservaciones());
            ps.setString(6, orden.getDiagnosticoPresuntivo());
            ps.setString(7, orden.getSintomas());
            ps.setInt(8, orden.getIdMascota());
            ps.setInt(9, orden.getIdVeterinario());
            ps.setInt(10, orden.getIdOrden());
            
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
     * Eliminar orden
     */
    public boolean eliminar(int id) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "DELETE FROM ordenes_veterinarias WHERE id_orden = ?";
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
     * Cambiar estado de orden
     */
    public boolean cambiarEstado(int id, String estado) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "UPDATE ordenes_veterinarias SET estado = ? WHERE id_orden = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, estado);
            ps.setInt(2, id);
            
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
     * Mapear ResultSet a BeanOrden
     */
    private BeanOrden mapearOrden(ResultSet rs) throws SQLException {
        BeanOrden orden = new BeanOrden();
        orden.setIdOrden(rs.getInt("id_orden"));
        orden.setFechaOrden(rs.getDate("fecha_orden"));
        orden.setTipoExamen(rs.getString("tipo_examen"));
        orden.setPrioridad(rs.getString("prioridad"));
        orden.setEstado(rs.getString("estado"));
        orden.setObservaciones(rs.getString("observaciones"));
        orden.setDiagnosticoPresuntivo(rs.getString("diagnostico_presuntivo"));
        orden.setSintomas(rs.getString("sintomas"));
        orden.setIdMascota(rs.getInt("id_mascota"));
        orden.setIdVeterinario(rs.getInt("id_veterinario"));
        orden.setNombreMascota(rs.getString("nombre_mascota"));
        orden.setEspecieMascota(rs.getString("especie_mascota"));
        orden.setNombreVeterinario(rs.getString("nombre_veterinario"));
        orden.setEspecialidadVeterinario(rs.getString("especialidad_veterinario"));
        return orden;
    }
}