/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Conexion.Conexion;
import MODELO.Retiro;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RetiroDAO {
    
   public boolean registrarRetiro(int idMatricula) throws SQLException {
    String sqlInsertRetiro = "INSERT INTO retiro(id_matricula, codigo, fecha_hora) VALUES (?, ?, NOW())";
    String sqlUpdateMatricula = "UPDATE matricula SET estado=2 WHERE id_matricula=?";
    String sqlGetAlumno = "SELECT id_alumno FROM matricula WHERE id_matricula=?";

    try (Connection con = Conexion.getConnection()) {
        con.setAutoCommit(false);
        try {
            // 1️⃣ Generar código del retiro
            String codigo = generarCodigoRetiro();

            // 2️⃣ Insertar retiro
            try (PreparedStatement ps = con.prepareStatement(sqlInsertRetiro)) {
                ps.setInt(1, idMatricula);
                ps.setString(2, codigo);
                ps.executeUpdate();
            }

            // 3️⃣ Cambiar estado de la matrícula a 2 (retirada)
            try (PreparedStatement ps = con.prepareStatement(sqlUpdateMatricula)) {
                ps.setInt(1, idMatricula);
                ps.executeUpdate();
            }

            // 4️⃣ Obtener idAlumno
            int idAlumno = -1;
            try (PreparedStatement ps = con.prepareStatement(sqlGetAlumno)) {
                ps.setInt(1, idMatricula);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) idAlumno = rs.getInt("id_alumno");
            }

            // 5️⃣ Cambiar estado del alumno a 2 (retirado)
            if (idAlumno != -1) {
                AlumnoDAO alumnoDAO = new AlumnoDAO();
                alumnoDAO.modificarEstado(idAlumno, 2);
            }

            con.commit();
            return true;
        } catch (Exception e) {
            con.rollback();
            throw e;
        } finally {
            con.setAutoCommit(true);
        }
    }
}
    public String generarCodigoRetiro() throws SQLException {
    String sql = "SELECT codigo FROM retiro ORDER BY id_retiro DESC LIMIT 1";
    try (Connection c = Conexion.getConnection();
         Statement s = c.createStatement();
         ResultSet rs = s.executeQuery(sql)) {

        if (rs.next()) {
            String last = rs.getString("codigo");      // último código
            int num = Integer.parseInt(last.substring(1)); // quitar la "R"
            return String.format("R%04d", num + 1);       // R0001, R0002, ...
        } else {
            return "R0001"; // primer retiro
        }
    }
}
    
   public boolean cancelarRetiro(int idRetiro) throws SQLException {
    String sqlGetMatricula = "SELECT id_matricula FROM retiro WHERE id_retiro=?";
    String sqlDelete = "DELETE FROM retiro WHERE id_retiro=?";
   String sqlUpdateMatricula = "UPDATE matricula SET estado=0 WHERE id_matricula=?";
    String sqlGetAlumno = "SELECT id_alumno FROM matricula WHERE id_matricula=?";
    String sqlUpdateAlumno = "UPDATE alumno SET estado=0 WHERE id_alumno=?";

    try (Connection con = Conexion.getConnection()) {
        con.setAutoCommit(false);
        try {
            int idMatricula = -1;
            try (PreparedStatement ps = con.prepareStatement(sqlGetMatricula)) {
                ps.setInt(1, idRetiro);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    idMatricula = rs.getInt("id_matricula");
                }
            }

            if (idMatricula == -1) {
                con.rollback();
                return false;
            }

            // 1️⃣ Eliminar retiro
            try (PreparedStatement ps = con.prepareStatement(sqlDelete)) {
                ps.setInt(1, idRetiro);
                ps.executeUpdate();
            }

            // 2️⃣ Cambiar estado de la matrícula a 1 (matriculada)
            try (PreparedStatement ps = con.prepareStatement(sqlUpdateMatricula)) {
                ps.setInt(1, idMatricula);
                ps.executeUpdate();
            }

            // 3️⃣ Obtener idAlumno
            int idAlumno = -1;
            try (PreparedStatement ps = con.prepareStatement(sqlGetAlumno)) {
                ps.setInt(1, idMatricula);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    idAlumno = rs.getInt("id_alumno");
                }
            }

            // 4️⃣ Cambiar estado del alumno a 0 (registrado)
            if (idAlumno != -1) {
                try (PreparedStatement ps = con.prepareStatement(sqlUpdateAlumno)) {
                    ps.setInt(1, idAlumno);
                    ps.executeUpdate();
                }
            }

            con.commit();
            return true;
        } catch (Exception e) {
            con.rollback();
            throw e;
        } finally {
            con.setAutoCommit(true);
        }
    }
}
    public List<Retiro> listar() throws SQLException {
    List<Retiro> lista = new ArrayList<>();
    String sql = "SELECT r.id_retiro, r.codigo, r.id_matricula, " +
                 "a.nombres AS alumno, c.asignatura AS curso, r.fecha_hora " +
                 "FROM retiro r " +
                 "INNER JOIN matricula m ON r.id_matricula = m.id_matricula " +
                 "INNER JOIN alumno a ON m.id_alumno = a.id_alumno " +
                 "INNER JOIN curso c ON m.id_curso = c.id_curso " +
                 "ORDER BY r.fecha_hora DESC";

    try (Connection con = Conexion.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            Retiro r = new Retiro();
            r.setId(rs.getInt("id_retiro"));
            r.setCodigo(rs.getString("codigo"));
            r.setIdMatricula(rs.getInt("id_matricula"));
            r.setNombreAlumno(rs.getString("alumno"));
            r.setNombreCurso(rs.getString("curso")); // ahora toma asignatura
            r.setFechaHora(rs.getTimestamp("fecha_hora").toLocalDateTime());
            lista.add(r);
        }
    }
    return lista;
}
}

