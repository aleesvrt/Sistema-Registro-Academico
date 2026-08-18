
package INTERFAZ;

import Conexion.Conexion;
import java.sql.*;
import DAO.AlumnoDAO;
import MODELO.Alumno;

import java.io.File;
import java.util.List;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import java.io.File;
import java.io.PrintWriter;
import javax.swing.JTable;



public class PanelAlumno extends javax.swing.JFrame {

    public PanelAlumno() {
        initComponents();
        pack();
        setLocationRelativeTo(null);

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        txtIdAlumno = new javax.swing.JTextField();
        txtCodAlumno = new javax.swing.JTextField();
        txtNombres = new javax.swing.JTextField();
        txtApellidos = new javax.swing.JTextField();
        txtDni = new javax.swing.JTextField();
        txtEdad = new javax.swing.JTextField();
        txtCelular = new javax.swing.JTextField();
        txtEstado = new javax.swing.JTextField();
        btnListar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnAdicionar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnExportar = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblAlumno = new javax.swing.JTable();
        btnLimpiar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setTitle("Panel Alumno");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 213, 80));
        jLabel9.setText("Id:");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 213, 80));
        jLabel8.setText("Código:");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 213, 80));
        jLabel3.setText("Nombres:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 213, 80));
        jLabel4.setText("Apellidos:");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 213, 80));
        jLabel5.setText("Dni:");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 213, 80));
        jLabel6.setText("Edad:");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 213, 80));
        jLabel7.setText("Celular:");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 213, 80));
        jLabel10.setText("Estado:");

        txtIdAlumno.setEditable(false);
        txtIdAlumno.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        txtCodAlumno.setEditable(false);
        txtCodAlumno.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        txtNombres.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        txtApellidos.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        txtDni.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        txtEdad.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        txtCelular.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        txtEstado.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel8)
                    .addComponent(jLabel10)
                    .addComponent(jLabel7)
                    .addComponent(jLabel6)
                    .addComponent(jLabel5)
                    .addComponent(jLabel4)
                    .addComponent(jLabel3)
                    .addComponent(jLabel9))
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtIdAlumno)
                    .addComponent(txtCodAlumno)
                    .addComponent(txtNombres)
                    .addComponent(txtApellidos)
                    .addComponent(txtDni)
                    .addComponent(txtEdad)
                    .addComponent(txtCelular)
                    .addComponent(txtEstado, javax.swing.GroupLayout.DEFAULT_SIZE, 207, Short.MAX_VALUE))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(txtIdAlumno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(txtCodAlumno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtNombres, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtApellidos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtDni, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtEdad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtCelular, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(txtEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 50, 360, 400));

        btnListar.setBackground(new java.awt.Color(0, 0, 0));
        btnListar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnListar.setForeground(new java.awt.Color(255, 255, 255));
        btnListar.setText("Listar");
        btnListar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnListarActionPerformed(evt);
            }
        });
        getContentPane().add(btnListar, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 460, 120, -1));

        btnVolver.setBackground(new java.awt.Color(0, 0, 0));
        btnVolver.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnVolver.setForeground(new java.awt.Color(255, 255, 255));
        btnVolver.setText("Volver");
        btnVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverActionPerformed(evt);
            }
        });
        getContentPane().add(btnVolver, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 490, 120, -1));

        btnModificar.setBackground(new java.awt.Color(0, 0, 0));
        btnModificar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnModificar.setForeground(new java.awt.Color(255, 255, 255));
        btnModificar.setText("Modificar");
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });
        getContentPane().add(btnModificar, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 490, 110, -1));

        btnAdicionar.setBackground(new java.awt.Color(0, 0, 0));
        btnAdicionar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnAdicionar.setForeground(new java.awt.Color(255, 255, 255));
        btnAdicionar.setText("Adicionar");
        btnAdicionar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAdicionarActionPerformed(evt);
            }
        });
        getContentPane().add(btnAdicionar, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 460, 230, -1));

        btnEliminar.setBackground(new java.awt.Color(0, 0, 0));
        btnEliminar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnEliminar.setForeground(new java.awt.Color(255, 255, 255));
        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        getContentPane().add(btnEliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 490, 110, -1));

        btnExportar.setBackground(new java.awt.Color(0, 0, 0));
        btnExportar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnExportar.setForeground(new java.awt.Color(255, 255, 255));
        btnExportar.setText("Exportar");
        btnExportar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportarActionPerformed(evt);
            }
        });
        getContentPane().add(btnExportar, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 520, 180, -1));

        btnBuscar.setBackground(new java.awt.Color(0, 0, 0));
        btnBuscar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnBuscar.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        getContentPane().add(btnBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 520, 170, -1));

        jPanel2.setBackground(new java.awt.Color(102, 102, 102));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 213, 80));
        jLabel2.setText("REGISTRO DE ALUMNOS");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, -1, -1));

        tblAlumno.setBackground(new java.awt.Color(204, 204, 204));
        tblAlumno.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        tblAlumno.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        tblAlumno.setModel(new javax.swing.table.DefaultTableModel(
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
        tblAlumno.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblAlumnoMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblAlumno);

        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 100, 580, 430));

        btnLimpiar.setBackground(new java.awt.Color(0, 0, 0));
        btnLimpiar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLimpiar.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        jPanel2.add(btnLimpiar, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 60, 120, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/logointerfaces.png"))); // NOI18N
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 10, 90, 80));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1020, 590));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnListarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnListarActionPerformed
        try {
            AlumnoDAO dao = new AlumnoDAO();
            List<Alumno> lista = dao.listarTodos();

            DefaultTableModel modelo = new DefaultTableModel(
                    new Object[]{"ID", "Código", "Nombres", "Apellidos", "DNI", "Edad", "Celular", "Estado"}, 0
            );

            for (Alumno a : lista) {
                modelo.addRow(new Object[]{
                    a.getId(),
                    a.getCodigo(),
                    a.getNombres(),
                    a.getApellidos(),
                    a.getDni(),
                    a.getEdad(),
                    a.getCelular(),
                    a.getEstado()
                });
            }

            tblAlumno.setModel(modelo);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al listar alumnos: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnListarActionPerformed

    private void tblAlumnoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblAlumnoMouseClicked
        try {
            int fila = tblAlumno.getSelectedRow();
            int ID = Integer.parseInt(tblAlumno.getValueAt(fila, 0).toString());
            PreparedStatement ps;
            ResultSet res;
            Conexion co = new Conexion();
            Connection con = co.getConnection();
            ps = con.prepareStatement("SELECT id_alumno, codigo, nombres, apellidos, dni, edad, celular, estado FROM alumno WHERE id_alumno=?");
            ps.setInt(1, ID);
            res = ps.executeQuery();

            while (res.next()) {
                txtIdAlumno.setText(String.valueOf(ID));
                txtCodAlumno.setText(res.getString("codigo"));
                txtNombres.setText(res.getString("nombres"));
                txtApellidos.setText(res.getString("apellidos"));
                txtDni.setText(res.getString("dni"));
                txtEdad.setText(res.getString("edad"));
                txtCelular.setText(res.getString("celular"));
                txtEstado.setText(res.getString("estado"));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al seleccionar: " + e.toString());
        }
    }//GEN-LAST:event_tblAlumnoMouseClicked

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        this.dispose();
        Principal menu = new Principal();
        menu.setVisible(true);
    }//GEN-LAST:event_btnVolverActionPerformed

    private void btnAdicionarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdicionarActionPerformed
        try {
            Alumno a = new Alumno();
            a.setNombres(txtNombres.getText().trim());
            a.setApellidos(txtApellidos.getText().trim());
            a.setDni(txtDni.getText().trim());
            a.setEdad(Integer.parseInt(txtEdad.getText().trim()));
            a.setCelular(txtCelular.getText().trim());

            AlumnoDAO dao = new AlumnoDAO();
            dao.adicionar(a);

            DefaultTableModel model = (DefaultTableModel) tblAlumno.getModel();
            model.addRow(new Object[]{
                a.getId(),
                a.getCodigo(),
                a.getNombres(),
                a.getApellidos(),
                a.getDni(),
                a.getEdad(),
                a.getCelular(),
                a.getEstado()
            });

            JOptionPane.showMessageDialog(this,
                    "Alumno añadido con código: " + a.getCodigo());

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Error al registrar: " + ex.getMessage());
        } catch (NumberFormatException nf) {
            JOptionPane.showMessageDialog(this,
                    "Edad inválida. Debe ser un número.");
        }
    }//GEN-LAST:event_btnAdicionarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        int fila = tblAlumno.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un alumno en la tabla.");
            return;
        }

        try {
            Alumno a = new Alumno();
            a.setId(Integer.parseInt(txtIdAlumno.getText()));
            a.setCodigo(txtCodAlumno.getText());
            a.setNombres(txtNombres.getText().trim());
            a.setApellidos(txtApellidos.getText().trim());
            a.setDni(txtDni.getText().trim());
            a.setEdad(Integer.parseInt(txtEdad.getText().trim()));
            a.setCelular(txtCelular.getText().trim());
            a.setEstado(Integer.parseInt(txtEstado.getText().trim()));

            AlumnoDAO dao = new AlumnoDAO();
            int respuesta = dao.modificar(a);

            if (respuesta > 0) {
                JOptionPane.showMessageDialog(this, "Alumno actualizado correctamente.");

                tblAlumno.setValueAt(a.getNombres(), fila, 2);
                tblAlumno.setValueAt(a.getApellidos(), fila, 3);
                tblAlumno.setValueAt(a.getDni(), fila, 4);
                tblAlumno.setValueAt(a.getEdad(), fila, 5);
                tblAlumno.setValueAt(a.getCelular(), fila, 6);
                tblAlumno.setValueAt(a.getEstado(), fila, 7);
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo actualizar el alumno.");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error en la base de datos: " + ex.getMessage());
        } catch (NumberFormatException nf) {
            JOptionPane.showMessageDialog(this, "Edad o Estado inválido.");
        }
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        int fila = tblAlumno.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un alumno en la tabla.");
            return;
        }

        int id = (int) tblAlumno.getValueAt(fila, 0);

        int confirm = JOptionPane.showConfirmDialog(this,
                "¿Eliminar alumno seleccionado?", "Confirmar", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                AlumnoDAO dao = new AlumnoDAO();
                dao.eliminar(id);

                DefaultTableModel modelo = (DefaultTableModel) tblAlumno.getModel();
                modelo.removeRow(fila);

                JOptionPane.showMessageDialog(this, "Alumno eliminado correctamente.");
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Error al eliminar: " + ex.getMessage());
            }
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        txtIdAlumno.setText("");
        txtCodAlumno.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtDni.setText("");
        txtEdad.setText("");
        txtCelular.setText("");
        txtEstado.setText("");
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnExportarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportarActionPerformed
        exportarArchivo();
    }//GEN-LAST:event_btnExportarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        String texto = "";

        // Prioridad de búsqueda (puedes cambiar el orden)
        if (!txtNombres.getText().trim().isEmpty()) {
            texto = txtNombres.getText().trim();
        } else if (!txtApellidos.getText().trim().isEmpty()) {
            texto = txtApellidos.getText().trim();
        } else if (!txtDni.getText().trim().isEmpty()) {
            texto = txtDni.getText().trim();
        } else if (!txtCelular.getText().trim().isEmpty()) {
            texto = txtCelular.getText().trim();
        }

        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese un valor a buscar");
            return;
        }

        DefaultTableModel modelo = (DefaultTableModel) tblAlumno.getModel();
        modelo.setRowCount(0); // Limpia tabla

        String sql = "SELECT id_alumno, codigo, nombres, apellidos, dni, edad, celular, estado "
        + "FROM alumno WHERE nombres LIKE ? "
        + "OR apellidos LIKE ? "
        + "OR dni LIKE ? "
        + "OR celular LIKE ?";

        try {
            Conexion co = new Conexion();
            Connection con = co.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            String parametro = "%" + texto + "%";
            ps.setString(1, parametro);
            ps.setString(2, parametro);
            ps.setString(3, parametro);
            ps.setString(4, parametro);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                modelo.addRow(new Object[]{
                    rs.getInt("id_alumno"),
                    rs.getString("codigo"),
                    rs.getString("nombres"),
                    rs.getString("apellidos"),
                    rs.getString("dni"),
                    rs.getInt("edad"),
                    rs.getString("celular"),
                    rs.getInt("estado")
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al buscar: " + e.getMessage());
        }

    }//GEN-LAST:event_btnBuscarActionPerformed
    public void exportarArchivo() {
    // 1. Obtener TODOS los índices de las filas seleccionadas
    int[] filasSeleccionadas = tblAlumno.getSelectedRows(); // CORRECCIÓN: tblAlumno

    if (filasSeleccionadas.length == 0) {
        JOptionPane.showMessageDialog(null, "❌ Por favor, seleccione al menos una fila de la tabla para exportar.");
        return;
    }

    JFileChooser chooser = new JFileChooser();
    chooser.setDialogTitle("Guardar archivo de exportación");

    // Configurar filtros de extensión
    FileNameExtensionFilter filtroCSV = new FileNameExtensionFilter("Archivo CSV (*.csv)", "csv");
    FileNameExtensionFilter filtroExcel = new FileNameExtensionFilter("Archivo Excel (*.xlsx)", "xlsx");
    chooser.addChoosableFileFilter(filtroCSV);
    chooser.addChoosableFileFilter(filtroExcel);
    chooser.setAcceptAllFileFilterUsed(false);

    int result = chooser.showSaveDialog(this);
    if (result == JFileChooser.APPROVE_OPTION) {
        File archivo = chooser.getSelectedFile();
        javax.swing.filechooser.FileFilter selectedFilter = chooser.getFileFilter();

        DefaultTableModel modelo = (DefaultTableModel) tblAlumno.getModel(); // CORRECCIÓN: tblAlumno

        // 2. Crear un array de arrays para almacenar todas las filas seleccionadas
        Object[][] datosMultiplesFilas = new Object[filasSeleccionadas.length][modelo.getColumnCount()];

        for (int i = 0; i < filasSeleccionadas.length; i++) {
            int indiceFila = filasSeleccionadas[i];
            Object[] datosFila = new Object[modelo.getColumnCount()];

            // Llenar los datos de cada columna para la fila actual
            for (int j = 0; j < modelo.getColumnCount(); j++) {
                datosFila[j] = modelo.getValueAt(indiceFila, j);
            }
            datosMultiplesFilas[i] = datosFila;
        }

        // 3. Llamar a las funciones de exportación Múltiple
        if (selectedFilter == filtroCSV) {
            archivo = asegurarExtension(archivo, ".csv");
            exportarCSV_MultiplesFilas(archivo, tblAlumno, datosMultiplesFilas); // CORRECCIÓN: tblAlumno
        } else if (selectedFilter == filtroExcel) {
            archivo = asegurarExtension(archivo, ".xlsx");
            exportarExcel_MultiplesFilas(archivo, tblAlumno, datosMultiplesFilas); // CORRECCIÓN: tblAlumno
        }
    }
}

    public File asegurarExtension(File archivo, String extensionEsperada) {
    if (!archivo.getName().toLowerCase().endsWith(extensionEsperada)) {
        return new File(archivo.getAbsolutePath() + extensionEsperada);
    }
    return archivo;
}

    public void exportarCSV_MultiplesFilas(File archivo, JTable tabla, Object[][] datosMultiplesFilas) {
    try (PrintWriter writer = new PrintWriter(archivo)) {

        writer.write('\uFEFF'); // Soporte para caracteres especiales

        // ENCABEZADOS
        for (int i = 0; i < tabla.getColumnCount(); i++) {
            writer.print(tabla.getColumnName(i));
            if (i < tabla.getColumnCount() - 1) {
                writer.print(",");
            }
        }
        writer.println();

        // FILAS SELECCIONADAS
        for (Object[] fila : datosMultiplesFilas) {
            for (int j = 0; j < fila.length; j++) {
                writer.print(fila[j] == null ? "" : fila[j].toString());
                if (j < fila.length - 1) {
                    writer.print(",");
                }
            }
            writer.println();
        }

        JOptionPane.showMessageDialog(null, "✔ Archivo CSV exportado correctamente.");

    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "❌ Error al exportar CSV: " + e.getMessage());
    }
}

    public void exportarExcel_MultiplesFilas(File archivo, JTable tabla, Object[][] datosMultiplesFilas) {
    try {
        org.apache.poi.xssf.usermodel.XSSFWorkbook workbook = new org.apache.poi.xssf.usermodel.XSSFWorkbook();
        org.apache.poi.xssf.usermodel.XSSFSheet hoja = workbook.createSheet("Alumnos");

        // 1. Encabezados
        org.apache.poi.ss.usermodel.Row header = hoja.createRow(0);
        for (int i = 0; i < tabla.getColumnCount(); i++) {
            header.createCell(i).setCellValue(tabla.getColumnName(i));
        }

        // 2. Filas seleccionadas
        for (int i = 0; i < datosMultiplesFilas.length; i++) {
            org.apache.poi.ss.usermodel.Row filaExcel = hoja.createRow(i + 1);
            Object[] fila = datosMultiplesFilas[i];

            for (int j = 0; j < fila.length; j++) {
                filaExcel.createCell(j).setCellValue(String.valueOf(fila[j]));
            }
        }

        java.io.FileOutputStream out = new java.io.FileOutputStream(archivo);
        workbook.write(out);
        out.close();
        workbook.close();

        JOptionPane.showMessageDialog(null, "Archivo Excel exportado correctamente.");

    } catch (Exception ex) {
        JOptionPane.showMessageDialog(null, "Error al exportar Excel: " + ex.getMessage());
    }
}


        // *** MÉTODO DE BÚSQUEDA CORREGIDO (anteriormente 'cargartabla') ***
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
        java.util.logging.Logger.getLogger(PanelAlumno.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    } catch (InstantiationException ex) {
        java.util.logging.Logger.getLogger(PanelAlumno.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    } catch (IllegalAccessException ex) {
        java.util.logging.Logger.getLogger(PanelAlumno.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    } catch (javax.swing.UnsupportedLookAndFeelException ex) {
        java.util.logging.Logger.getLogger(PanelAlumno.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    }
    //</editor-fold>

    /* Create and display the form */
    java.awt.EventQueue.invokeLater(new Runnable() {
        public void run() {
            new PanelAlumno().setVisible(true);
        }
    });
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdicionar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnExportar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnListar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblAlumno;
    private javax.swing.JTextField txtApellidos;
    private javax.swing.JTextField txtCelular;
    private javax.swing.JTextField txtCodAlumno;
    private javax.swing.JTextField txtDni;
    private javax.swing.JTextField txtEdad;
    private javax.swing.JTextField txtEstado;
    private javax.swing.JTextField txtIdAlumno;
    private javax.swing.JTextField txtNombres;
    // End of variables declaration//GEN-END:variables
}
