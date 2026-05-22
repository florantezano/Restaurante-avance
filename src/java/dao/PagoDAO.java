package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import model.Pago;
import utils.Conexion;

public class PagoDAO {

    public List<Pago> listar() {
        List<Pago> lista = new ArrayList<>();
        String sql = "SELECT pg.*, CONCAT(u.nombres, ' ', u.apellidos) AS nombre_cajero "
                + "FROM pago pg INNER JOIN usuario u ON pg.id_usuario = u.id_usuario "
                + "ORDER BY pg.fecha_pago DESC";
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

    public boolean registrar(Pago p) {
        Connection cn = null;
        try {
            cn = Conexion.getConnection();
            cn.setAutoCommit(false);

            String sql = "INSERT INTO pago (id_pedido, monto, metodo_pago, id_usuario, referencia) "
                    + "VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement ps = cn.prepareStatement(sql)) {
                ps.setInt(1, p.getIdPedido());
                ps.setDouble(2, p.getMonto());
                ps.setString(3, p.getMetodoPago());
                ps.setInt(4, p.getIdUsuario());
                ps.setString(5, p.getReferencia());
                ps.executeUpdate();
            }

            try (PreparedStatement ps = cn.prepareStatement(
                    "UPDATE pedido SET estado = 'PAGADO' WHERE id_pedido = ?")) {
                ps.setInt(1, p.getIdPedido());
                ps.executeUpdate();
            }

            try (PreparedStatement ps = cn.prepareStatement(
                    "UPDATE mesa SET estado = 'LIBRE' WHERE id_mesa = "
                    + "(SELECT id_mesa FROM pedido WHERE id_pedido = ?)")) {
                ps.setInt(1, p.getIdPedido());
                ps.executeUpdate();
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

    public boolean editar(Pago p) {
        String sql = "UPDATE pago SET id_pedido=?, monto=?, metodo_pago=?, id_usuario=?, referencia=? "
                + "WHERE id_pago=?";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, p.getIdPedido());
            ps.setDouble(2, p.getMonto());
            ps.setString(3, p.getMetodoPago());
            ps.setInt(4, p.getIdUsuario());
            ps.setString(5, p.getReferencia());
            ps.setInt(6, p.getIdPago());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM pago WHERE id_pago = ?";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public Pago buscarPorId(int id) {
        String sql = "SELECT pg.*, CONCAT(u.nombres, ' ', u.apellidos) AS nombre_cajero "
                + "FROM pago pg INNER JOIN usuario u ON pg.id_usuario = u.id_usuario "
                + "WHERE pg.id_pago = ?";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public double totalVentasHoy() {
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

    private Pago mapear(ResultSet rs) throws Exception {
        Pago p = new Pago();
        p.setIdPago(rs.getInt("id_pago"));
        p.setIdPedido(rs.getInt("id_pedido"));
        p.setMonto(rs.getDouble("monto"));
        p.setMetodoPago(rs.getString("metodo_pago"));
        Timestamp ts = rs.getTimestamp("fecha_pago");
        if (ts != null) {
            p.setFechaPago(ts.toLocalDateTime());
        }
        p.setIdUsuario(rs.getInt("id_usuario"));
        p.setNombreCajero(rs.getString("nombre_cajero"));
        p.setReferencia(rs.getString("referencia"));
        return p;
    }
}
