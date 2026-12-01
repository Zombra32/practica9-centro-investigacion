/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

/**
 *
 * @author carlos
 */
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Proyecto;

public class ProyectoController {

    public boolean insertar(Proyecto p) {
        String sql = "INSERT INTO proyecto (nombre_proyecto, estado, id_director) VALUES (?, ?, ?)";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNombreProyecto());
            ps.setString(2, p.getEstado());
            ps.setInt(3, p.getIdDirector());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar proyecto: " + e.getMessage());
            return false;
        }
    }

    public List<Proyecto> listar() {
        List<Proyecto> lista = new ArrayList<>();
        String sql = "SELECT id_proyecto, nombre_proyecto, estado, id_director FROM proyecto ORDER BY id_proyecto";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Proyecto p = new Proyecto(
                    rs.getInt("id_proyecto"),
                    rs.getString("nombre_proyecto"),
                    rs.getString("estado"),
                    rs.getInt("id_director")
                );
                lista.add(p);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar proyectos: " + e.getMessage());
        }
        return lista;
    }

    public boolean actualizar(Proyecto p) {
        String sql = "UPDATE proyecto SET nombre_proyecto = ?, estado = ?, id_director = ? WHERE id_proyecto = ?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNombreProyecto());
            ps.setString(2, p.getEstado());
            ps.setInt(3, p.getIdDirector());
            ps.setInt(4, p.getIdProyecto());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar proyecto: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int idProyecto) {
        String sql = "DELETE FROM proyecto WHERE id_proyecto = ?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idProyecto);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar proyecto: " + e.getMessage());
            return false;
        }
    }
}
