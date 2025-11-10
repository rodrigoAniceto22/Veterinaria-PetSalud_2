package mysql;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import bean.BeanResultado;
import util.SqlDBConn;

/**
 * Clase SQL para operaciones CRUD de Resultados Veterinarios
 * Veterinaria PetSalud
 */
public class Sql_Resultado {
    
    /**
     * Listar todos los resultados
     */
    public List<BeanResultado> listarTodos() {
        List<BeanResultado> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "SELECT r.*, o.tipo_examen, m.nombre as nombre_mascota, CONCAT(v.nombres, ' ', v.apellidos) as nombre_veterinario " +
                        "FROM resultados_veterinarios r " +
                        "INNER JOIN ordenes_veterinarias o ON r.id_orden = o.id_orden " +
                        "INNER JOIN mascotas m ON o.id_mascota = m.id_mascota " +
                        "INNER JOIN veterinarios v ON o.id_veterinario = v.id_veterinario " +
                        "ORDER BY r.fecha_resultado DESC";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                BeanResultado resultado = mapearResultado(rs);
                lista.add(resultado);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SqlDBConn.closeResources(conn, ps, rs);
        }
        return lista;
    }
    
    /**
     * Buscar resultado por ID
     */
    public BeanResultado buscarPorId(int id) {
        BeanResultado resultado = null;
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "SELECT r.*, o.tipo_examen, m.nombre as nombre_mascota, CONCAT(v.nombres, ' ', v.apellidos) as nombre_veterinario " +
                        "FROM resultados_veterinarios r " +
                        "INNER JOIN ordenes_veterinarias o ON r.id_orden = o.id_orden " +
                        "INNER JOIN mascotas m ON o.id_mascota = m.id_mascota " +
                        "INNER JOIN veterinarios v ON o.id_veterinario = v.id_veterinario " +
                        "WHERE r.id_resultado = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            
            if (rs.next()) {
                resultado = mapearResultado(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SqlDBConn.closeResources(conn, ps, rs);
        }
        return resultado;
    }
    
    /**
     * Buscar resultados por orden
     */
    public List<BeanResultado> buscarPorOrden(int idOrden) {
        List<BeanResultado> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "SELECT r.*, o.tipo_examen, m.nombre as nombre_mascota, CONCAT(v.nombres, ' ', v.apellidos) as nombre_veterinario " +
                        "FROM resultados_veterinarios r " +
                        "INNER JOIN ordenes_veterinarias o ON r.id_orden = o.id_orden " +
                        "INNER JOIN mascotas m ON o.id_mascota = m.id_mascota " +
                        "INNER JOIN veterinarios v ON o.id_veterinario = v.id_veterinario " +
                        "WHERE r.id_orden = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, idOrden);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                BeanResultado resultado = mapearResultado(rs);
                lista.add(resultado);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SqlDBConn.closeResources(conn, ps, rs);
        }
        return lista;
    }
    
    /**
     * Listar resultados pendientes de validación
     */
    public List<BeanResultado> listarPendientes() {
        List<BeanResultado> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "SELECT r.*, o.tipo_examen, m.nombre as nombre_mascota, CONCAT(v.nombres, ' ', v.apellidos) as nombre_veterinario " +
                        "FROM resultados_veterinarios r " +
                        "INNER JOIN ordenes_veterinarias o ON r.id_orden = o.id_orden " +
                        "INNER JOIN mascotas m ON o.id_mascota = m.id_mascota " +
                        "INNER JOIN veterinarios v ON o.id_veterinario = v.id_veterinario " +
                        "WHERE r.validado = 0 " +
                        "ORDER BY r.fecha_resultado DESC";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                BeanResultado resultado = mapearResultado(rs);
                lista.add(resultado);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SqlDBConn.closeResources(conn, ps, rs);
        }
        return lista;
    }
    
    /**
     * Agregar nuevo resultado
     */
    public boolean agregar(BeanResultado resultado) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "INSERT INTO resultados_veterinarios (fecha_resultado, descripcion, valores, valores_referencia, conclusiones, recomendaciones, validado, metodo_analisis, observaciones_tecnicas, id_orden) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setTimestamp(1, new java.sql.Timestamp(resultado.getFechaResultado().getTime()));
            ps.setString(2, resultado.getDescripcion());
            ps.setString(3, resultado.getValores());
            ps.setString(4, resultado.getValoresReferencia());
            ps.setString(5, resultado.getConclusiones());
            ps.setString(6, resultado.getRecomendaciones());
            ps.setBoolean(7, resultado.isValidado());
            ps.setString(8, resultado.getMetodoAnalisis());
            ps.setString(9, resultado.getObservacionesTecnicas());
            ps.setInt(10, resultado.getIdOrden());
            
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
     * Actualizar resultado
     */
    public boolean actualizar(BeanResultado resultado) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "UPDATE resultados_veterinarios SET fecha_resultado=?, descripcion=?, valores=?, valores_referencia=?, conclusiones=?, recomendaciones=?, validado=?, metodo_analisis=?, observaciones_tecnicas=?, id_orden=? " +
                        "WHERE id_resultado=?";
            ps = conn.prepareStatement(sql);
            ps.setTimestamp(1, new java.sql.Timestamp(resultado.getFechaResultado().getTime()));
            ps.setString(2, resultado.getDescripcion());
            ps.setString(3, resultado.getValores());
            ps.setString(4, resultado.getValoresReferencia());
            ps.setString(5, resultado.getConclusiones());
            ps.setString(6, resultado.getRecomendaciones());
            ps.setBoolean(7, resultado.isValidado());
            ps.setString(8, resultado.getMetodoAnalisis());
            ps.setString(9, resultado.getObservacionesTecnicas());
            ps.setInt(10, resultado.getIdOrden());
            ps.setInt(11, resultado.getIdResultado());
            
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
     * Validar resultado
     */
    public boolean validar(int id) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "UPDATE resultados_veterinarios SET validado = 1, fecha_validacion = NOW() WHERE id_resultado = ?";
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
     * Eliminar resultado
     */
    public boolean eliminar(int id) {
        Connection conn = null;
        PreparedStatement ps = null;
        
        try {
            conn = SqlDBConn.getConnection();
            String sql = "DELETE FROM resultados_veterinarios WHERE id_resultado = ?";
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
     * Mapear ResultSet a BeanResultado
     */
    private BeanResultado mapearResultado(ResultSet rs) throws SQLException {
        BeanResultado resultado = new BeanResultado();
        resultado.setIdResultado(rs.getInt("id_resultado"));
        resultado.setFechaResultado(rs.getTimestamp("fecha_resultado"));
        resultado.setDescripcion(rs.getString("descripcion"));
        resultado.setValores(rs.getString("valores"));
        resultado.setValoresReferencia(rs.getString("valores_referencia"));
        resultado.setConclusiones(rs.getString("conclusiones"));
        resultado.setRecomendaciones(rs.getString("recomendaciones"));
        resultado.setValidado(rs.getBoolean("validado"));
        resultado.setFechaValidacion(rs.getTimestamp("fecha_validacion"));
        resultado.setEntregado(rs.getBoolean("entregado"));
        resultado.setFechaEntrega(rs.getTimestamp("fecha_entrega"));
        resultado.setMetodoAnalisis(rs.getString("metodo_analisis"));
        resultado.setObservacionesTecnicas(rs.getString("observaciones_tecnicas"));
        resultado.setIdOrden(rs.getInt("id_orden"));
        resultado.setTipoExamen(rs.getString("tipo_examen"));
        resultado.setNombreMascota(rs.getString("nombre_mascota"));
        resultado.setNombreVeterinario(rs.getString("nombre_veterinario"));
        return resultado;
    }
}