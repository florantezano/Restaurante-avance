package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import utils.Conexion;

public class ReporteDAO {

    public double ventasDelDia() {
        String sql = "SELECT COALESCE(SUM(monto), 0) AS total FROM pago WHERE DATE(fecha_pago) = CURDATE()";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getDouble("total");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public int pedidosDelDia() {
        String sql = "SELECT COUNT(*) AS total FROM pedido WHERE DATE(fecha_pedido) = CURDATE()";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public List<Map<String, Object>> productosMasVendidos() {
        List<Map<String, Object>> lista = new ArrayList<>();
        String sql = "SELECT pr.nombre, SUM(d.cantidad) AS total_vendido "
                + "FROM pedido_detalle d "
                + "INNER JOIN producto pr ON d.id_producto = pr.id_producto "
                + "GROUP BY pr.id_producto, pr.nombre "
                + "ORDER BY total_vendido DESC LIMIT 10";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Map<String, Object> fila = new HashMap<>();
                fila.put("nombre", rs.getString("nombre"));
                fila.put("total", rs.getInt("total_vendido"));
                lista.add(fila);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public int contarStockBajo() {
        String sql = "SELECT COUNT(*) AS total FROM inventario WHERE stock_actual <= stock_minimo";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}
