package dao;

import model.Funcionario;
import util.Conexion;

import java.sql.*;
import java.util.*;

public class FuncionarioDAO {

    public void insertar(Funcionario f) throws SQLException {
        String sql = "INSERT INTO Funcionario (tipo_id, numero_id, nombres, apellidos, estado_civil, sexo, direccion, telefono, fecha_nacimiento) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = Conexion.getConexion();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, f.getTipoId());
            stmt.setString(2, f.getNumeroId());
            stmt.setString(3, f.getNombres());
            stmt.setString(4, f.getApellidos());
            stmt.setString(5, f.getEstadoCivil());
            stmt.setString(6, f.getSexo());
            stmt.setString(7, f.getDireccion());
            stmt.setString(8, f.getTelefono());
            stmt.setDate(9, new java.sql.Date(f.getFechaNacimiento().getTime()));
            stmt.executeUpdate();
        }
    }

    public List<Funcionario> listar() throws SQLException {
        List<Funcionario> lista = new ArrayList<>();
        String sql = "SELECT * FROM Funcionario";
        try (Connection conn = Conexion.getConexion();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Funcionario f = new Funcionario();
                f.setId_funcionario(rs.getInt("id_funcionario"));
                f.setTipoId(rs.getString("tipo_id"));
                f.setNumeroId(rs.getString("numero_id"));
                f.setNombres(rs.getString("nombres"));
                f.setApellidos(rs.getString("apellidos"));
                f.setEstadoCivil(rs.getString("estado_civil"));
                f.setSexo(rs.getString("sexo"));
                f.setDireccion(rs.getString("direccion"));
                f.setTelefono(rs.getString("telefono"));
                f.setFechaNacimiento(rs.getDate("fecha_nacimiento"));
                lista.add(f);
            }
        }
        return lista;
    }

    public void actualizar(Funcionario funcionario) throws SQLException {
        String sql = "UPDATE funcionario SET nombres=?, apellidos=?, numero_id=?, telefono=? WHERE id_funcionario=?";
        try (Connection conn = Conexion.getConexion();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, funcionario.getNombres());
            stmt.setString(2, funcionario.getApellidos());
            stmt.setString(3, funcionario.getNumeroId());
            stmt.setString(4, funcionario.getTelefono());
            stmt.setInt(5, funcionario.getId_funcionario());
            stmt.executeUpdate();
        }
    }

    public void eliminar(int id_funcionario) throws SQLException {
        String sql = "DELETE FROM funcionario WHERE id_funcionario = ?";
        try (Connection conn = Conexion.getConexion();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id_funcionario);
            stmt.executeUpdate();
        }
    }
}