package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.Producto;
import utils.Conexion;

public class ProductoDAO {

    public List<Producto> listar() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT p.*, c.nombre AS nombre_categoria, "
                + "COALESCE(i.stock_actual, 0) AS stock_actual "
                + "FROM producto p "
                + "INNER JOIN categoria c ON p.id_categoria = c.id_categoria "
                + "LEFT JOIN inventario i ON p.id_producto = i.id_producto "
                + "ORDER BY p.id_producto";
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

    public boolean registrar(Producto p) {
        String sql = "INSERT INTO producto (nombre, descripcion, precio, id_categoria, activo) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getDescripcion());
            ps.setDouble(3, p.getPrecio());
            ps.setInt(4, p.getIdCategoria());
            ps.setInt(5, p.isActivo() ? 1 : 0);
            if (ps.executeUpdate() > 0) {
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (keys.next()) {
                        int idProducto = keys.getInt(1);
                        p.setIdProducto(idProducto);
                        crearInventarioInicial(cn, idProducto);
                    }
                }
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean editar(Producto p) {
        String sql = "UPDATE producto SET nombre=?, descripcion=?, precio=?, "
                + "id_categoria=?, activo=? WHERE id_producto=?";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getDescripcion());
            ps.setDouble(3, p.getPrecio());
            ps.setInt(4, p.getIdCategoria());
            ps.setInt(5, p.isActivo() ? 1 : 0);
            ps.setInt(6, p.getIdProducto());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "UPDATE producto SET activo = 0 WHERE id_producto = ?";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public Producto buscarPorId(int id) {
        String sql = "SELECT p.*, c.nombre AS nombre_categoria, "
                + "COALESCE(i.stock_actual, 0) AS stock_actual "
                + "FROM producto p "
                + "INNER JOIN categoria c ON p.id_categoria = c.id_categoria "
                + "LEFT JOIN inventario i ON p.id_producto = i.id_producto "
                + "WHERE p.id_producto = ?";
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

    public List<Producto> listarActivos() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT p.*, c.nombre AS nombre_categoria, "
                + "COALESCE(i.stock_actual, 0) AS stock_actual "
                + "FROM producto p "
                + "INNER JOIN categoria c ON p.id_categoria = c.id_categoria "
                + "LEFT JOIN inventario i ON p.id_producto = i.id_producto "
                + "WHERE p.activo = 1 ORDER BY p.nombre";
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

    private void crearInventarioInicial(Connection cn, int idProducto) throws Exception {
        String sql = "INSERT INTO inventario (id_producto, stock_actual, stock_minimo) VALUES (?, 0, 5)";
        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idProducto);
            ps.executeUpdate();
        }
    }

    private Producto mapear(ResultSet rs) throws Exception {
        Producto p = new Producto();
        p.setIdProducto(rs.getInt("id_producto"));
        p.setNombre(rs.getString("nombre"));
        p.setDescripcion(rs.getString("descripcion"));
        p.setPrecio(rs.getDouble("precio"));
        p.setIdCategoria(rs.getInt("id_categoria"));
        p.setNombreCategoria(rs.getString("nombre_categoria"));
        p.setActivo(rs.getInt("activo") == 1);
        p.setStockActual(rs.getInt("stock_actual"));
        return p;
    }
}
