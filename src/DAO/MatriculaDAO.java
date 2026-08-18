/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import java.sql.*;
import Conexion.Conexion;
import MODELO.Matricula;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class MatriculaDAO {
    public List<Matricula> listar() throws SQLException {
        List<Matricula> lista = new ArrayList<>();
    String sql = "SELECT m.id_matricula, m.codigo, " +
             "CONCAT(a.nombres, ' ', a.apellidos) AS alumno, " +
             "c.asignatura AS curso, " +
             "m.fecha_hora, m.estado " +
             "FROM matricula m " +
             "INNER JOIN alumno a ON m.id_alumno = a.id_alumno " +
             "INNER JOIN curso c ON m.id_curso = c.id_curso";

    try (Connection con = Conexion.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            Matricula m = new Matricula();
            m.setId(rs.getInt("id_matricula"));
            m.setCodigo(rs.getString("codigo"));
            m.setNombreAlumno(rs.getString("alumno"));   
            m.setNombreCurso(rs.getString("curso"));     
            m.setFechaHora(rs.getTimestamp("fecha_hora").toLocalDateTime());
            m.setEstado(rs.getInt("estado"));
            lista.add(m);
        }
    }
    return lista;
    }
    
    public String generarCodigo() throws SQLException {
        String sql = "SELECT codigo FROM matricula ORDER BY id_matricula DESC LIMIT 1";
        try ( Connection c = Conexion.getConnection();  Statement s = c.createStatement();  ResultSet rs = s.executeQuery(sql)) {
            if (rs.next()) {
                String last = rs.getString("codigo");
                int num = Integer.parseInt(last.substring(1));
                return String.format("M%04d", num + 1);
            } else {
                return "M0001";
            }
        }
    }
    
    public boolean existeMatricula(int idAlumno, int idCurso) throws SQLException {
        String sql = "SELECT 1 FROM matricula WHERE id_alumno=? AND id_curso=?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idAlumno);
            ps.setInt(2, idCurso);
            ResultSet rs = ps.executeQuery();
            return rs.next(); 
        }
    }
    
    public boolean matricularAlumno(int idAlumno, int idCurso) throws SQLException {
    String sqlVerificarActiva = "SELECT COUNT(*) FROM matricula WHERE id_alumno=? AND id_curso=? AND estado=1";
    String sqlVerificarInactiva = "SELECT id_matricula FROM matricula WHERE id_alumno=? AND id_curso=? AND estado=0";
    String sqlInsertar = "INSERT INTO matricula(codigo, id_alumno, id_curso, fecha_hora, estado) VALUES (?, ?, ?, NOW(), 1)";
    String sqlReactivar = "UPDATE matricula SET estado=1, fecha_hora=NOW() WHERE id_matricula=?";
    String sqlActualizarAlumno = "UPDATE alumno SET estado=1 WHERE id_alumno=?";

    try (Connection con = Conexion.getConnection()) {
        // 1️⃣ Verificar si ya está matriculado con estado=1
        try (PreparedStatement ps = con.prepareStatement(sqlVerificarActiva)) {
            ps.setInt(1, idAlumno);
            ps.setInt(2, idCurso);
            ResultSet rs = ps.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                return false; // Ya tiene matrícula activa
            }
        }

        boolean exito = false;

        // 2️⃣ Verificar si existe una matrícula inactiva
        int idMatriculaInactiva = -1;
        try (PreparedStatement ps = con.prepareStatement(sqlVerificarInactiva)) {
            ps.setInt(1, idAlumno);
            ps.setInt(2, idCurso);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                idMatriculaInactiva = rs.getInt("id_matricula");
            }
        }

        // 3️⃣ Si existe matrícula inactiva → reactivar
        if (idMatriculaInactiva != -1) {
            try (PreparedStatement ps = con.prepareStatement(sqlReactivar)) {
                ps.setInt(1, idMatriculaInactiva);
                exito = ps.executeUpdate() > 0;
            }
        } else {
            // 4️⃣ Si no existe ninguna → crear nueva matrícula
            String nuevoCodigo = generarCodigo();
            try (PreparedStatement ps = con.prepareStatement(sqlInsertar)) {
                ps.setString(1, nuevoCodigo);
                ps.setInt(2, idAlumno);
                ps.setInt(3, idCurso);
                exito = ps.executeUpdate() > 0;
            }
        }

        // 5️⃣ Si se insertó/reactivó matrícula → actualizar estado del alumno
        if (exito) {
            try (PreparedStatement ps = con.prepareStatement(sqlActualizarAlumno)) {
                ps.setInt(1, idAlumno);
                ps.executeUpdate();
            }
        }

        return exito;
    }
}
    
    public boolean cancelarMatricula(int idMatricula) throws SQLException {
    String sql = "UPDATE matricula SET estado = 0, fecha_hora = NOW() WHERE id_matricula = ?";
    try (Connection con = Conexion.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, idMatricula);
        return ps.executeUpdate() > 0; 
    }
}
}