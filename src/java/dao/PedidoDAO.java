package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import model.DetallePedido;
import model.Pedido;
import utils.Conexion;

public class PedidoDAO {

    public List<Pedido> listar() {
        List<Pedido> lista = new ArrayList<>();
        String sql = "SELECT p.*, m.numero AS numero_mesa, "
                + "CONCAT(u.nombres, ' ', u.apellidos) AS nombre_mesero "
                + "FROM pedido p "
                + "LEFT JOIN mesa m ON p.id_mesa = m.id_mesa "
                + "INNER JOIN usuario u ON p.id_usuario = u.id_usuario "
                + "ORDER BY p.fecha_pedido DESC";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearCabecera(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    /**
     * Registra pedido y un detalle. Asigna {@code idPedido} al objeto pedido si tiene éxito.
     */
    public boolean registrar(Pedido p, DetallePedido detalle) {
        Connection cn = null;
        try {
            cn = Conexion.getConnection();
            cn.setAutoCommit(false);

            String sqlPed = "INSERT INTO pedido (id_mesa, id_usuario, estado, total, observaciones) "
                    + "VALUES (?, ?, ?, ?, ?)";
            int idPedido;
            try (PreparedStatement ps = cn.prepareStatement(sqlPed, Statement.RETURN_GENERATED_KEYS)) {
                if (p.getIdMesa() > 0) {
                    ps.setInt(1, p.getIdMesa());
                } else {
                    ps.setNull(1, java.sql.Types.INTEGER);
                }
                ps.setInt(2, p.getIdUsuario());
                ps.setString(3, p.getEstado() != null ? p.getEstado() : "PENDIENTE");
                ps.setDouble(4, detalle.getSubtotal());
                ps.setString(5, p.getObservaciones());
                ps.executeUpdate();
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    keys.next();
                    idPedido = keys.getInt(1);
                }
            }
            p.setIdPedido(idPedido);

            String sqlDet = "INSERT INTO pedido_detalle "
                    + "(id_pedido, id_producto, cantidad, precio_unitario, subtotal, estado_item) "
                    + "VALUES (?, ?, ?, ?, ?, 'PENDIENTE')";
            try (PreparedStatement ps = cn.prepareStatement(sqlDet)) {
                ps.setInt(1, idPedido);
                ps.setInt(2, detalle.getIdProducto());
                ps.setInt(3, detalle.getCantidad());
                ps.setDouble(4, detalle.getPrecioUnitario());
                ps.setDouble(5, detalle.getSubtotal());
                ps.executeUpdate();
            }

            if (p.getIdMesa() > 0) {
                try (PreparedStatement ps = cn.prepareStatement(
                        "UPDATE mesa SET estado = 'OCUPADA' WHERE id_mesa = ?")) {
                    ps.setInt(1, p.getIdMesa());
                    ps.executeUpdate();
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

    public boolean editar(Pedido p) {
        String sql = "UPDATE pedido SET id_mesa=?, id_usuario=?, estado=?, total=?, observaciones=? "
                + "WHERE id_pedido=?";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            if (p.getIdMesa() > 0) {
                ps.setInt(1, p.getIdMesa());
            } else {
                ps.setNull(1, java.sql.Types.INTEGER);
            }
            ps.setInt(2, p.getIdUsuario());
            ps.setString(3, p.getEstado());
            ps.setDouble(4, p.getTotal());
            ps.setString(5, p.getObservaciones());
            ps.setInt(6, p.getIdPedido());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "UPDATE pedido SET estado = 'CANCELADO' WHERE id_pedido = ?";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public Pedido buscarPorId(int id) {
        String sql = "SELECT p.*, m.numero AS numero_mesa, "
                + "CONCAT(u.nombres, ' ', u.apellidos) AS nombre_mesero "
                + "FROM pedido p "
                + "LEFT JOIN mesa m ON p.id_mesa = m.id_mesa "
                + "INNER JOIN usuario u ON p.id_usuario = u.id_usuario "
                + "WHERE p.id_pedido = ?";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Pedido ped = mapearCabecera(rs);
                    ped.setDetalles(listarDetalles(id));
                    return ped;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Pedido> listarPorEstado(String estado) {
        List<Pedido> lista = new ArrayList<>();
        String sql = "SELECT p.*, m.numero AS numero_mesa, "
                + "CONCAT(u.nombres, ' ', u.apellidos) AS nombre_mesero "
                + "FROM pedido p "
                + "LEFT JOIN mesa m ON p.id_mesa = m.id_mesa "
                + "INNER JOIN usuario u ON p.id_usuario = u.id_usuario "
                + "WHERE p.estado = ? ORDER BY p.fecha_pedido";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, estado);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearCabecera(rs));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public List<DetallePedido> listarDetalles(int idPedido) {
        List<DetallePedido> lista = new ArrayList<>();
        String sql = "SELECT d.*, pr.nombre AS nombre_producto FROM pedido_detalle d "
                + "INNER JOIN producto pr ON d.id_producto = pr.id_producto "
                + "WHERE d.id_pedido = ?";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idPedido);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearDetalle(rs));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean actualizarEstado(int idPedido, String estado) {
        String sql = "UPDATE pedido SET estado = ? WHERE id_pedido = ?";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, estado);
            ps.setInt(2, idPedido);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private DetallePedido mapearDetalle(ResultSet rs) throws Exception {
        DetallePedido d = new DetallePedido();
        d.setIdDetalle(rs.getInt("id_detalle"));
        d.setIdPedido(rs.getInt("id_pedido"));
        d.setIdProducto(rs.getInt("id_producto"));
        d.setNombreProducto(rs.getString("nombre_producto"));
        d.setCantidad(rs.getInt("cantidad"));
        d.setPrecioUnitario(rs.getDouble("precio_unitario"));
        d.setSubtotal(rs.getDouble("subtotal"));
        d.setEstadoItem(rs.getString("estado_item"));
        return d;
    }

    private Pedido mapearCabecera(ResultSet rs) throws Exception {
        Pedido p = new Pedido();
        p.setIdPedido(rs.getInt("id_pedido"));
        int idMesa = rs.getInt("id_mesa");
        if (!rs.wasNull()) {
            p.setIdMesa(idMesa);
        }
        int numeroMesa = rs.getInt("numero_mesa");
        p.setNumeroMesa(rs.wasNull() ? 0 : numeroMesa);
        p.setIdUsuario(rs.getInt("id_usuario"));
        p.setNombreMesero(rs.getString("nombre_mesero"));
        Timestamp ts = rs.getTimestamp("fecha_pedido");
        if (ts != null) {
            p.setFechaPedido(ts.toLocalDateTime());
        }
        p.setEstado(rs.getString("estado"));
        p.setTotal(rs.getDouble("total"));
        p.setObservaciones(rs.getString("observaciones"));
        return p;
    }
}
