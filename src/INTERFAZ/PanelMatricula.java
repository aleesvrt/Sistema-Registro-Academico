/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package INTERFAZ;

import Conexion.Conexion;
import DAO.CursoDAO;
import DAO.MatriculaDAO;
import MODELO.Matricula;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.time.format.DateTimeFormatter;

public class PanelMatricula extends javax.swing.JFrame {

    public PanelMatricula() {
       initComponents();
       cargarAlumnos();
       cargarCursos();
       pack();
       setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaMatricula = new javax.swing.JTable();
        btnMatricular = new javax.swing.JButton();
        btnCancelarMatricula = new javax.swing.JButton();
        btnListarMatricula = new javax.swing.JButton();
        btnRegistroRe = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        cbxAlumno = new javax.swing.JComboBox<>();
        cbxCurso = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();

        setTitle("Panel Matrícula");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(102, 102, 102));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 213, 80));
        jLabel2.setText("REGISTRO DE MATRÍCULAS");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 10, -1, 40));

        tablaMatricula.setBackground(new java.awt.Color(204, 204, 204));
        tablaMatricula.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        tablaMatricula.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        tablaMatricula.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tablaMatricula);

        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 200, 690, 230));

        btnMatricular.setBackground(new java.awt.Color(0, 0, 0));
        btnMatricular.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnMatricular.setForeground(new java.awt.Color(255, 255, 255));
        btnMatricular.setText("Matricular");
        btnMatricular.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMatricularActionPerformed(evt);
            }
        });
        jPanel2.add(btnMatricular, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 200, 140, 32));

        btnCancelarMatricula.setBackground(new java.awt.Color(0, 0, 0));
        btnCancelarMatricula.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnCancelarMatricula.setForeground(new java.awt.Color(255, 255, 255));
        btnCancelarMatricula.setText("Cancelar Matricula");
        btnCancelarMatricula.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarMatriculaActionPerformed(evt);
            }
        });
        jPanel2.add(btnCancelarMatricula, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 250, -1, 32));

        btnListarMatricula.setBackground(new java.awt.Color(0, 0, 0));
        btnListarMatricula.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnListarMatricula.setForeground(new java.awt.Color(255, 255, 255));
        btnListarMatricula.setText("Listar Matriculas");
        btnListarMatricula.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnListarMatriculaActionPerformed(evt);
            }
        });
        jPanel2.add(btnListarMatricula, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 300, 160, 32));

        btnRegistroRe.setBackground(new java.awt.Color(0, 0, 0));
        btnRegistroRe.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnRegistroRe.setForeground(new java.awt.Color(255, 255, 255));
        btnRegistroRe.setText("Registrar Retiro");
        btnRegistroRe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistroReActionPerformed(evt);
            }
        });
        jPanel2.add(btnRegistroRe, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 350, 140, 32));

        btnVolver.setBackground(new java.awt.Color(0, 0, 0));
        btnVolver.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnVolver.setForeground(new java.awt.Color(255, 255, 255));
        btnVolver.setText("Volver");
        btnVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverActionPerformed(evt);
            }
        });
        jPanel2.add(btnVolver, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, -1, 32));

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 213, 80));
        jLabel3.setText("Alumno:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 213, 80));
        jLabel4.setText("Curso:");

        cbxAlumno.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cbxAlumno.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbxAlumno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxAlumnoActionPerformed(evt);
            }
        });

        cbxCurso.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cbxCurso.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbxCurso.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxCursoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(cbxAlumno, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(cbxCurso, javax.swing.GroupLayout.PREFERRED_SIZE, 257, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(cbxAlumno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbxCurso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(28, Short.MAX_VALUE))
        );

        jPanel2.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 60, -1, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/logointerfaces.png"))); // NOI18N
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(865, 10, -1, 80));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1010, 520));

        pack();
    }// </editor-fold>//GEN-END:initComponents
    private void cargarAlumnos() {
    String sql = "SELECT DISTINCT CONCAT(nombres,' ',apellidos) AS nombreCompleto FROM alumno";
    try (Connection con = Conexion.getConnection();
         Statement st = con.createStatement();
         ResultSet rs = st.executeQuery(sql)) {
        cbxAlumno.removeAllItems();
        while (rs.next()) {
            cbxAlumno.addItem(rs.getString("nombreCompleto"));
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error al cargar alumnos: " + e.getMessage());
    }
}

private void cargarCursos() {
    String sql = "SELECT DISTINCT asignatura FROM curso"; 
    try (Connection con = Conexion.getConnection();
         Statement st = con.createStatement();
         ResultSet rs = st.executeQuery(sql)) {
        cbxCurso.removeAllItems(); 
        while (rs.next()) {
            cbxCurso.addItem(rs.getString("asignatura"));
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error al cargar cursos: " + e.getMessage());
    }
}

    private int obtenerIdAlumno(String nombreCompleto) {
        int id = -1;
        String sql = "SELECT id_alumno FROM alumno WHERE CONCAT(nombres,' ',apellidos)=?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombreCompleto);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) id = rs.getInt("id_alumno");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al obtener ID Alumno: " + e.getMessage());
        }
        return id;
    }
    
    private int obtenerIdCurso(String asignatura) {
        int id = -1;
        String sql = "SELECT id_curso FROM curso WHERE asignatura=?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, asignatura);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) id = rs.getInt("id_curso");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al obtener ID Curso: " + e.getMessage());
        }
        return id;
    }

    private void cbxAlumnoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxAlumnoActionPerformed
       
    }//GEN-LAST:event_cbxAlumnoActionPerformed

    private void cbxCursoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxCursoActionPerformed
      
    }//GEN-LAST:event_cbxCursoActionPerformed

    private void btnMatricularActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMatricularActionPerformed
    try {
        String alumno = cbxAlumno.getSelectedItem().toString();
        String curso = cbxCurso.getSelectedItem().toString();

        int idAlumno = obtenerIdAlumno(alumno);
        int idCurso = obtenerIdCurso(curso);

        if (idAlumno == -1 || idCurso == -1) {
            JOptionPane.showMessageDialog(this, "Alumno o curso no encontrado.");
            return;
        }

        MatriculaDAO dao = new MatriculaDAO();
        boolean exito = dao.matricularAlumno(idAlumno, idCurso);

        if (exito) {
            JOptionPane.showMessageDialog(this, "Matrícula registrada correctamente.");

            btnListarMatricula.doClick(); 
        } else {
            JOptionPane.showMessageDialog(this, "El alumno ya está matriculado en este curso.");
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error al matricular: " + e.getMessage());
    }   
    }//GEN-LAST:event_btnMatricularActionPerformed

    private void btnCancelarMatriculaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarMatriculaActionPerformed
       int fila = tablaMatricula.getSelectedRow();
    if (fila == -1) {
        JOptionPane.showMessageDialog(this, "Seleccione una matrícula en la tabla.");
        return;
    }

    int idMatricula = (int) tablaMatricula.getValueAt(fila, 0);

    int confirm = JOptionPane.showConfirmDialog(this, 
            "¿Está seguro de cancelar esta matrícula?", "Confirmar",
            JOptionPane.YES_NO_OPTION);

    if (confirm != JOptionPane.YES_OPTION) {
        return;
    }

    try {
        MatriculaDAO dao = new MatriculaDAO();
        boolean exito = dao.cancelarMatricula(idMatricula); 

        if (exito) {
            JOptionPane.showMessageDialog(this, "Matrícula cancelada correctamente.");
            btnListarMatricula.doClick(); 
        } else {
            JOptionPane.showMessageDialog(this, "Error al cancelar la matrícula.");
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
    }//GEN-LAST:event_btnCancelarMatriculaActionPerformed

    private void btnListarMatriculaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnListarMatriculaActionPerformed
        try {
        MatriculaDAO dao = new MatriculaDAO();
        List<Matricula> lista = dao.listar();

        DefaultTableModel modelo = new DefaultTableModel(
                new Object[]{"ID", "Código", "Alumno", "Curso", "Fecha/Hora", "Estado"}, 0);

        for (Matricula m : lista) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            modelo.addRow(new Object[]{
                m.getId(),
                m.getCodigo(),
                m.getNombreAlumno(),
                m.getNombreCurso(),
                m.getFechaHora().format(formatter),
                m.getEstadoTexto()  // ✅ ahora devuelve "Registrado", "Matriculado" o "Retirado"
            });
        }
        tablaMatricula.setModel(modelo);

    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Error al listar matrículas: " + ex.getMessage());
    }
    }//GEN-LAST:event_btnListarMatriculaActionPerformed

    private void btnRegistroReActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistroReActionPerformed
      int fila = tablaMatricula.getSelectedRow();
    if (fila == -1) {
        JOptionPane.showMessageDialog(this, "Seleccione una matrícula de la tabla.");
        return;
    }

    // Tomar el valor de la primera columna (ID)
    Object valor = tablaMatricula.getValueAt(fila, 0);
    int idMatricula;

    if (valor instanceof Integer) {
        idMatricula = (Integer) valor;  // ya es int
    } else {
        idMatricula = Integer.parseInt(valor.toString()); // si viene como String
    }

    // Abrir el panel de retiros con el ID
    PanelRetiro retiro = new PanelRetiro(idMatricula);
    retiro.setVisible(true);
    retiro.setLocationRelativeTo(this);
    }//GEN-LAST:event_btnRegistroReActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        this.dispose();
        Principal menu = new Principal();
        menu.setVisible(true);
    }//GEN-LAST:event_btnVolverActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(PanelMatricula.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PanelMatricula.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PanelMatricula.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PanelMatricula.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PanelMatricula().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelarMatricula;
    private javax.swing.JButton btnListarMatricula;
    private javax.swing.JButton btnMatricular;
    private javax.swing.JButton btnRegistroRe;
    private javax.swing.JButton btnVolver;
    private javax.swing.JComboBox<String> cbxAlumno;
    private javax.swing.JComboBox<String> cbxCurso;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablaMatricula;
    // End of variables declaration//GEN-END:variables
}
