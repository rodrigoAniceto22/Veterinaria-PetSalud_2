package mysql;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import bean.BeanTomaMuestra;
import util.SqlDBConn;

/**
 * Clase SQL para operaciones CRUD de Toma de Muestras
 * Veterinaria PetSalud
 */
public class Sql_TomaMuestra {
    
    /**
     * Listar todas las tomas de muestra
     */
    public List<BeanTomaMuestra> listarTodas() {
        List<BeanTomaMuestra> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "SELECT tm.*, o.tipo_examen, CONCAT(t.nombres, ' ', t.apellidos) as nombre_tecnico " +
                        "FROM toma_muestras_vet tm " +
                        "INNER JOIN ordenes_veterinarias o ON tm.id_orden = o.id_orden " +
                        "INNER JOIN tecnicos_veterinarios t ON tm.id_tecnico = t.id_tecnico " +
                        "ORDER BY tm.fecha_hora DESC";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                BeanTomaMuestra toma = mapearTomaMuestra(rs);
                lista.add(toma);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SqlDBConn.closeResources(conn, ps, rs);
        }
        return lista;
    }
    
    /**
     * Buscar toma de muestra por ID
     */
    public BeanTomaMuestra buscarPorId(int id) {
        BeanTomaMuestra toma = null;
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "SELECT tm.*, o.tipo_examen, CONCAT(t.nombres, ' ', t.apellidos) as nombre_tecnico " +
                        "FROM toma_muestras_vet tm " +
                        "INNER JOIN ordenes_veterinarias o ON tm.id_orden = o.id_orden " +
                        "INNER JOIN tecnicos_veterinarios t ON tm.id_tecnico = t.id_tecnico " +
                        "WHERE tm.id_toma = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            
            if (rs.next()) {
                toma = mapearTomaMuestra(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SqlDBConn.closeResources(conn, ps, rs);
        }
        return toma;
    }
    
    /**
     * Buscar toma de muestra por orden
     */
    public BeanTomaMuestra buscarPorOrden(int idOrden) {
        BeanTomaMuestra toma = null;
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "SELECT tm.*, o.tipo_examen, CONCAT(t.nombres, ' ', t.apellidos) as nombre_tecnico " +
                        "FROM toma_muestras_vet tm " +
                        "INNER JOIN ordenes_veterinarias o ON tm.id_orden = o.id_orden " +
                        "INNER JOIN tecnicos_veterinarios t ON tm.id_tecnico = t.id_tecnico " +
                        "WHERE tm.id_orden = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, idOrden);
            rs = ps.executeQuery();
            
            if (rs.next()) {
                toma = mapearTomaMuestra(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SqlDBConn.closeResources(conn, ps, rs);
        }
        return toma;
    }
    
    /**
     * Agregar nueva toma de muestra
     */
    public boolean agregar(BeanTomaMuestra toma) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "INSERT INTO toma_muestras_vet (fecha_hora, tipo_muestra, metodo_obtencion, volumen_muestra, condiciones_muestra, observaciones, estado, codigo_muestra, id_orden, id_tecnico) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setTimestamp(1, new java.sql.Timestamp(toma.getFechaHora().getTime()));
            ps.setString(2, toma.getTipoMuestra());
            ps.setString(3, toma.getMetodoObtencion());
            ps.setString(4, toma.getVolumenMuestra());
            ps.setString(5, toma.getCondicionesMuestra());
            ps.setString(6, toma.getObservaciones());
            ps.setString(7, toma.getEstado());
            ps.setString(8, toma.getCodigoMuestra());
            ps.setInt(9, toma.getIdOrden());
            ps.setInt(10, toma.getIdTecnico());
            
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
     * Actualizar toma de muestra
     */
    public boolean actualizar(BeanTomaMuestra toma) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "UPDATE toma_muestras_vet SET fecha_hora=?, tipo_muestra=?, metodo_obtencion=?, volumen_muestra=?, condiciones_muestra=?, observaciones=?, estado=?, codigo_muestra=?, id_orden=?, id_tecnico=? " +
                        "WHERE id_toma=?";
            ps = conn.prepareStatement(sql);
            ps.setTimestamp(1, new java.sql.Timestamp(toma.getFechaHora().getTime()));
            ps.setString(2, toma.getTipoMuestra());
            ps.setString(3, toma.getMetodoObtencion());
            ps.setString(4, toma.getVolumenMuestra());
            ps.setString(5, toma.getCondicionesMuestra());
            ps.setString(6, toma.getObservaciones());
            ps.setString(7, toma.getEstado());
            ps.setString(8, toma.getCodigoMuestra());
            ps.setInt(9, toma.getIdOrden());
            ps.setInt(10, toma.getIdTecnico());
            ps.setInt(11, toma.getIdToma());
            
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
     * Eliminar toma de muestra
     */
    public boolean eliminar(int id) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "DELETE FROM toma_muestras_vet WHERE id_toma = ?";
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
     * Mapear ResultSet a BeanTomaMuestra
     */
    private BeanTomaMuestra mapearTomaMuestra(ResultSet rs) throws SQLException {
        BeanTomaMuestra toma = new BeanTomaMuestra();
        toma.setIdToma(rs.getInt("id_toma"));
        toma.setFechaHora(rs.getTimestamp("fecha_hora"));
        toma.setTipoMuestra(rs.getString("tipo_muestra"));
        toma.setMetodoObtencion(rs.getString("metodo_obtencion"));
        toma.setVolumenMuestra(rs.getString("volumen_muestra"));
        toma.setCondicionesMuestra(rs.getString("condiciones_muestra"));
        toma.setObservaciones(rs.getString("observaciones"));
        toma.setEstado(rs.getString("estado"));
        toma.setCodigoMuestra(rs.getString("codigo_muestra"));
        toma.setIdOrden(rs.getInt("id_orden"));
        toma.setIdTecnico(rs.getInt("id_tecnico"));
        toma.setTipoExamen(rs.getString("tipo_examen"));
        toma.setNombreTecnico(rs.getString("nombre_tecnico"));
        return toma;
    }
}