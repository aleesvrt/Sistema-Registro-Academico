/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Conexion.Conexion;
import MODELO.Alumno;
import java.sql.Connection;
import java.sql.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AlumnoDAO {
    public List<Alumno> listarTodos() throws SQLException {
        List<Alumno> lista = new ArrayList<>();
        String sql = "SELECT * FROM alumno ORDER BY codigo";
        try ( Connection c = Conexion.getConnection();  PreparedStatement p = c.prepareStatement(sql);  ResultSet rs = p.executeQuery()) {
            while (rs.next()) {
                Alumno a = new Alumno();
                a.setId(rs.getInt("id_alumno"));
                a.setCodigo(rs.getString("codigo"));
                a.setNombres(rs.getString("nombres"));
                a.setApellidos(rs.getString("apellidos"));
                a.setDni(rs.getString("dni"));
                a.setEdad(rs.getInt("edad"));
                a.setCelular(rs.getString("celular"));
                a.setEstado(rs.getInt("estado"));
                lista.add(a);
            }
        }
        return lista;
    }
    
    private static final String PREFIJO = "A";
    public String generarCodigo() throws SQLException {
    String sql = "SELECT codigo FROM alumno ORDER BY id_alumno DESC LIMIT 1";
    try (Connection c = Conexion.getConnection();
         Statement s = c.createStatement();
         ResultSet rs = s.executeQuery(sql)) {
        if (rs.next()) {
            String last = rs.getString("codigo");
            int num = Integer.parseInt(last.substring(PREFIJO.length()));
            return String.format("%s%04d", PREFIJO, num + 1);
        } else {
            return PREFIJO + "0001";
        }
    }
}

    public boolean dniExiste(String dni) throws SQLException {
        String sql = "SELECT COUNT(*) FROM alumno WHERE dni = ?";
        try ( Connection c = Conexion.getConnection();  PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, dni);
            try ( ResultSet r = p.executeQuery()) {
                if (r.next()) {
                    return r.getInt(1) > 0;
                }
            }
        }
        return false;
    }

    public void adicionar(Alumno a) throws SQLException {
        if (dniExiste(a.getDni())) {
            throw new SQLException("El DNI ya existe.");
        }
        String codigo = generarCodigo();
        String sql = "INSERT INTO alumno (codigo, nombres, apellidos, dni, edad, celular, estado) VALUES (?,?,?,?,?,?,?)";
        try ( Connection c = Conexion.getConnection();  
            PreparedStatement p = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            p.setString(1, codigo);
            p.setString(2, a.getNombres());
            p.setString(3, a.getApellidos());
            p.setString(4, a.getDni());
            p.setInt(5, a.getEdad());
            p.setString(6, a.getCelular());
            p.setInt(7, 0); 
            p.executeUpdate();
            try ( ResultSet rs = p.getGeneratedKeys()) {
                if (rs.next()) {
                    a.setId(rs.getInt(1));
                }
            }
            a.setCodigo(codigo);
            a.setEstado(0);
        }
    }
    
    public int modificar(Alumno a) throws SQLException {
    int r = 0;
    String sql = "UPDATE alumno SET nombres=?, apellidos=?, dni=?, edad=?, celular=?, estado=? WHERE id_alumno=?";
    try (Connection cn = Conexion.getConnection();
         PreparedStatement ps = cn.prepareStatement(sql)) {

        ps.setString(1, a.getNombres());
        ps.setString(2, a.getApellidos());
        ps.setString(3, a.getDni());
        ps.setInt(4, a.getEdad());
        ps.setString(5, a.getCelular());
        ps.setInt(6, a.getEstado());
        ps.setInt(7, a.getId());

        r = ps.executeUpdate(); 
    }
    return r;
}
    
    public void eliminar(int id) throws SQLException {
        String sqlCheck = "SELECT estado FROM alumno WHERE id_alumno = ?";
        String sqlDelete = "DELETE FROM alumno WHERE id_alumno = ?";

        try ( Connection c = Conexion.getConnection()) {
            // 1. Verificar estado
            try ( PreparedStatement p = c.prepareStatement(sqlCheck)) {
                p.setInt(1, id);
                try ( ResultSet rs = p.executeQuery()) {
                    if (rs.next()) {
                        int estado = rs.getInt("estado");
                        if (estado != 2) {
                            throw new SQLException("No se puede eliminar: el alumno no está en estado 2 (RETIRADO).");
                        }
                    } else {
                        throw new SQLException("Alumno no existe.");
                    }
                }
            }

            try ( PreparedStatement p = c.prepareStatement(sqlDelete)) {
                p.setInt(1, id);
                p.executeUpdate();
            }
        }
    }
    public boolean modificarEstado(int idAlumno, int estado) throws SQLException {
    String sql = "UPDATE alumno SET estado=? WHERE id_alumno=?";
    try (Connection con = Conexion.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, estado);
        ps.setInt(2, idAlumno);
        return ps.executeUpdate() > 0;
    }
}
}

    
