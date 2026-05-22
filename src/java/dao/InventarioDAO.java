package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import model.Insumo;
import utils.Conexion;

public class InventarioDAO {

    public List<Insumo> listar() {
        List<Insumo> lista = new ArrayList<>();
        String sql = "SELECT i.*, p.nombre AS nombre_producto FROM inventario i "
                + "INNER JOIN producto p ON i.id_producto = p.id_producto "
                + "ORDER BY p.nombre";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public List<Insumo> listarStockBajo() {
        List<Insumo> lista = new ArrayList<>();
        String sql = "SELECT i.*, p.nombre AS nombre_producto FROM inventario i "
                + "INNER JOIN producto p ON i.id_producto = p.id_producto "
                + "WHERE i.stock_actual <= i.stock_minimo ORDER BY i.stock_actual";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean registrarMovimiento(int idProducto, String tipo, int cantidad,
            String motivo, int idUsuario) {
        Connection cn = null;
        try {
            cn = Conexion.getConnection();
            cn.setAutoCommit(false);

            String sqlMov = "INSERT INTO movimiento_inventario "
                    + "(id_producto, tipo, cantidad, motivo, id_usuario) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement ps = cn.prepareStatement(sqlMov)) {
                ps.setInt(1, idProducto);
                ps.setString(2, tipo);
                ps.setInt(3, cantidad);
                ps.setString(4, motivo);
                if (idUsuario > 0) {
                    ps.setInt(5, idUsuario);
                } else {
                    ps.setNull(5, java.sql.Types.INTEGER);
                }
                ps.executeUpdate();
            }

            int delta = "SALIDA".equals(tipo) ? -cantidad : cantidad;
            String sqlUpd = "UPDATE inventario SET stock_actual = stock_actual + ? "
                    + "WHERE id_producto = ?";
            try (PreparedStatement ps = cn.prepareStatement(sqlUpd)) {
                ps.setInt(1, delta);
                ps.setInt(2, idProducto);
                if (ps.executeUpdate() == 0) {
                    cn.rollback();
                    return false;
                }
            }

            cn.commit();
            return true;
        } catch (Exception e) {
            if (cn != null) {
                try {
                    cn.rollback();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
            e.printStackTrace();
            return false;
        } finally {
            if (cn != null) {
                try {
                    cn.setAutoCommit(true);
                    cn.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public boolean actualizarMinimo(int idInsumo, int stockMinimo) {
        String sql = "UPDATE inventario SET stock_minimo = ? WHERE id_inventario = ?";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, stockMinimo);
            ps.setInt(2, idInsumo);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private Insumo mapear(ResultSet rs) throws Exception {
        Insumo insumo = new Insumo();
        insumo.setIdInsumo(rs.getInt("id_inventario"));
        insumo.setIdProducto(rs.getInt("id_producto"));
        insumo.setNombre(rs.getString("nombre_producto"));
        insumo.setDescripcion("");
        insumo.setUnidadMedida("und");
        insumo.setStockActual(rs.getInt("stock_actual"));
        insumo.setStockMinimo(rs.getInt("stock_minimo"));
        insumo.setIdProveedor(0);
        insumo.setActivo(true);
        Timestamp ts = rs.getTimestamp("ultima_actualizacion");
        if (ts != null) {
            insumo.setUltimaActualizacion(ts.toLocalDateTime());
        }
        return insumo;
    }
}
