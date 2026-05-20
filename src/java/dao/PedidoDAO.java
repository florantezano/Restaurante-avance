package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import modelo.Pedido;
import modelo.Plato;
import util.Conexion;

public class PedidoDAO {

    public boolean insertar(Pedido pedido) {
        Connection cn = null;
        try {
            cn = Conexion.getConnection();
            cn.setAutoCommit(false);

            Plato plato = new PlatoDAO().buscarPorId(pedido.getIdPlato());
            if (plato == null) {
                return false;
            }
            double total = plato.getPrecio() * pedido.getCantidad();
            pedido.setTotal(total);

            String sqlPedido = "INSERT INTO pedido (id_cliente, total, estado) VALUES (?, ?, ?)";
            int idPedido;
            try (PreparedStatement ps = cn.prepareStatement(sqlPedido, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, pedido.getIdCliente());
                ps.setDouble(2, pedido.getTotal());
                ps.setString(3, pedido.getEstado() != null ? pedido.getEstado() : "PENDIENTE");
                ps.executeUpdate();
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (!keys.next()) {
                        cn.rollback();
                        return false;
                    }
                    idPedido = keys.getInt(1);
                }
            }

            String sqlDetalle = "INSERT INTO pedido_detalle (id_pedido, id_plato, cantidad, precio_unitario) "
                    + "VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = cn.prepareStatement(sqlDetalle)) {
                ps.setInt(1, idPedido);
                ps.setInt(2, pedido.getIdPlato());
                ps.setInt(3, pedido.getCantidad());
                ps.setDouble(4, plato.getPrecio());
                ps.executeUpdate();
            }

            cn.commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            if (cn != null) {
                try {
                    cn.rollback();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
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

    public List<Pedido> listar() {
        List<Pedido> lista = new ArrayList<>();
        String sql = "SELECT p.id_pedido, p.id_cliente, p.fecha_pedido, p.total, p.estado, "
                + "CONCAT(c.nombre, ' ', c.apellido) AS nombre_cliente, "
                + "d.id_plato, d.cantidad, pl.nombre AS nombre_plato "
                + "FROM pedido p "
                + "INNER JOIN cliente c ON p.id_cliente = c.id_cliente "
                + "LEFT JOIN pedido_detalle d ON p.id_pedido = d.id_pedido "
                + "LEFT JOIN plato pl ON d.id_plato = pl.id_plato "
                + "ORDER BY p.id_pedido DESC";
        try (Connection cn = Conexion.getConnection();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapearListado(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public Pedido buscarPorId(int id) {
        String sql = "SELECT p.id_pedido, p.id_cliente, p.fecha_pedido, p.total, p.estado, "
                + "d.id_plato, d.cantidad "
                + "FROM pedido p "
                + "LEFT JOIN pedido_detalle d ON p.id_pedido = d.id_pedido "
                + "WHERE p.id_pedido = ? LIMIT 1";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearEdicion(rs);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean actualizar(Pedido pedido) {
        Connection cn = null;
        try {
            cn = Conexion.getConnection();
            cn.setAutoCommit(false);

            Plato plato = new PlatoDAO().buscarPorId(pedido.getIdPlato());
            if (plato == null) {
                return false;
            }
            double total = plato.getPrecio() * pedido.getCantidad();
            pedido.setTotal(total);

            String sqlPedido = "UPDATE pedido SET id_cliente=?, total=?, estado=? WHERE id_pedido=?";
            try (PreparedStatement ps = cn.prepareStatement(sqlPedido)) {
                ps.setInt(1, pedido.getIdCliente());
                ps.setDouble(2, pedido.getTotal());
                ps.setString(3, pedido.getEstado());
                ps.setInt(4, pedido.getIdPedido());
                ps.executeUpdate();
            }

            String sqlDel = "DELETE FROM pedido_detalle WHERE id_pedido = ?";
            try (PreparedStatement ps = cn.prepareStatement(sqlDel)) {
                ps.setInt(1, pedido.getIdPedido());
                ps.executeUpdate();
            }

            String sqlDetalle = "INSERT INTO pedido_detalle (id_pedido, id_plato, cantidad, precio_unitario) "
                    + "VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = cn.prepareStatement(sqlDetalle)) {
                ps.setInt(1, pedido.getIdPedido());
                ps.setInt(2, pedido.getIdPlato());
                ps.setInt(3, pedido.getCantidad());
                ps.setDouble(4, plato.getPrecio());
                ps.executeUpdate();
            }

            cn.commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            if (cn != null) {
                try {
                    cn.rollback();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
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

    public boolean eliminar(int id) {
        String sql = "DELETE FROM pedido WHERE id_pedido = ?";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private Pedido mapearListado(ResultSet rs) throws Exception {
        Pedido p = new Pedido();
        p.setIdPedido(rs.getInt("id_pedido"));
        p.setIdCliente(rs.getInt("id_cliente"));
        p.setFechaPedido(rs.getString("fecha_pedido"));
        p.setTotal(rs.getDouble("total"));
        p.setEstado(rs.getString("estado"));
        p.setNombreCliente(rs.getString("nombre_cliente"));
        p.setIdPlato(rs.getInt("id_plato"));
        p.setCantidad(rs.getInt("cantidad"));
        p.setNombrePlato(rs.getString("nombre_plato"));
        return p;
    }

    private Pedido mapearEdicion(ResultSet rs) throws Exception {
        Pedido p = new Pedido();
        p.setIdPedido(rs.getInt("id_pedido"));
        p.setIdCliente(rs.getInt("id_cliente"));
        p.setFechaPedido(rs.getString("fecha_pedido"));
        p.setTotal(rs.getDouble("total"));
        p.setEstado(rs.getString("estado"));
        p.setIdPlato(rs.getInt("id_plato"));
        p.setCantidad(rs.getInt("cantidad"));
        return p;
    }
}
