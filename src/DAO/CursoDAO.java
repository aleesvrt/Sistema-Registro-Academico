/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import Conexion.Conexion;
import MODELO.Curso;
import java.sql.Connection;
import java.sql.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CursoDAO {
     public List<Curso> listarTodos() throws SQLException {
        List<Curso> list = new ArrayList<>();
        String sql = "SELECT * FROM curso ORDER BY codigo";
        try ( Connection c = Conexion.getConnection();  PreparedStatement p = c.prepareStatement(sql);  ResultSet rs = p.executeQuery()) {
            while (rs.next()) {
                Curso cur = new Curso();
                cur.setId(rs.getInt("id_curso"));
                cur.setCodigo(rs.getString("codigo"));
                cur.setAsignatura(rs.getString("asignatura"));
                cur.setCiclo(rs.getString("ciclo"));
                cur.setCreditos(rs.getInt("creditos"));
                cur.setHoras(rs.getInt("horas"));
                list.add(cur);
            }
        }
        return list;
    }
     
     private static final String PREFIJO = "C"; 
    public String generarCodigoCurso() throws SQLException {
    String sql = "SELECT codigo FROM curso ORDER BY id_curso DESC LIMIT 1";
    try (Connection c = Conexion.getConnection();
         Statement s = c.createStatement();
         ResultSet rs = s.executeQuery(sql)) {

        if (rs.next()) {
            String last = rs.getString("codigo"); 
            int num = Integer.parseInt(last.substring(PREFIJO.length()));
            return String.format("%s%03d", PREFIJO, num + 1);
        } else {
            return PREFIJO + "001"; 
        }
    }
}

    
    public boolean codigoExiste(String codigo) throws SQLException {
        String sql = "SELECT COUNT(*) FROM curso WHERE codigo = ?";
        try (Connection c = Conexion.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, codigo);
            try (ResultSet r = p.executeQuery()) {
                return r.next() && r.getInt(1) > 0;
            }
        }
    }


    public void adicionar(Curso c) throws SQLException {
    if (c.getCodigo() != null && !c.getCodigo().isEmpty()) {
        if (codigoExiste(c.getCodigo())) {
            throw new SQLException("El código de curso ya existe.");
        }
    } else {
        
        String codigo;
        do {
            codigo = generarCodigoCurso();
        } while (codigoExiste(codigo));
        c.setCodigo(codigo);
    }

    
    String sql = "INSERT INTO curso (codigo, asignatura, ciclo, creditos, horas) VALUES (?,?,?,?,?)";
    try (Connection conn = Conexion.getConnection();
         PreparedStatement p = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

        p.setString(1, c.getCodigo());
        p.setString(2, c.getAsignatura());
        p.setString(3, c.getCiclo());
        p.setInt(4, c.getCreditos());
        p.setInt(5, c.getHoras());
        p.executeUpdate();

       
        try (ResultSet rs = p.getGeneratedKeys()) {
            if (rs.next()) {
                c.setId(rs.getInt(1));
            }
        }
    }
}
    public int modificar(Curso c) throws SQLException {
    String sql = "UPDATE curso SET asignatura=?, ciclo=?, creditos=?, horas=? WHERE id_curso=?";
    try (Connection conn = Conexion.getConnection();
        PreparedStatement p = conn.prepareStatement(sql)) {
        p.setString(1, c.getAsignatura());
        p.setString(2, c.getCiclo());
        p.setInt(3, c.getCreditos());
        p.setInt(4, c.getHoras());
        p.setInt(5, c.getId());

        return p.executeUpdate(); 
    }
}
     public void eliminar(int id) throws SQLException {
    String sqlCheck = "SELECT COUNT(*) FROM matricula WHERE id_curso = ?";
    String sqlDelete = "DELETE FROM curso WHERE id_curso = ?";
    
        try ( Connection c = Conexion.getConnection()) {
            try ( PreparedStatement p = c.prepareStatement(sqlCheck)) {
                p.setInt(1, id);
                try ( ResultSet rs = p.executeQuery()) {
                    if (rs.next() && rs.getInt(1) > 0) {
                        throw new SQLException("No se puede eliminar: existen alumnos matriculados en este curso.");
                    }
                }
            }
            try ( PreparedStatement p = c.prepareStatement(sqlDelete)) {
                p.setInt(1, id);
                p.executeUpdate();
            }
        }
    }
}
