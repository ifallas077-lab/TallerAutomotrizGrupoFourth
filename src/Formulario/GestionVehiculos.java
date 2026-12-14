/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Formulario;

import dao.VehiculoDAO;
import modelo.Vehiculo;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;

/**
 *
 * @author crist
 */
public class GestionVehiculos extends javax.swing.JFrame {

    private String rol;
    private final VehiculoDAO vehiculoDAO = new VehiculoDAO();
    private ArrayList<Vehiculo> listaVehiculos = new ArrayList<>();
    private int filaSeleccionada = -1;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(GestionVehiculos.class.getName());

    /**
     * Creates new form GestionVehiculos
     */
    public GestionVehiculos() {
        initComponents();
        setLocationRelativeTo(null);
        configurarTabla();
        cargarTabla();
        limpiarFormulario();
    }

    private void configurarTabla() {
        DefaultTableModel modelo = new DefaultTableModel(
                new Object[]{"Placa", "Marca", "Modelo", "Año",
                    "Kilometraje", "Tipo", "Estado"}, 0) {

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tblVehiculos.setModel(modelo);
        tblVehiculos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblVehiculos.setAutoCreateRowSorter(false);
    }

    private void cargarTabla() {
        DefaultTableModel modelo = (DefaultTableModel) tblVehiculos.getModel();
        modelo.setRowCount(0);

        listaVehiculos = vehiculoDAO.listar();

        for (Vehiculo vehiculo : listaVehiculos) {
            modelo.addRow(new Object[]{
                vehiculo.getPlaca(),
                vehiculo.getMarca(),
                vehiculo.getModelo(),
                vehiculo.getAnio(),
                vehiculo.getKilometraje(),
                vehiculo.getTipo(),
                vehiculo.isEstado() ? "Activo" : "Inactivo"
            });
        }
    }

    private void limpiarFormulario() {
        txtPlaca.setText("");
        txtMarca.setText("");
        txtModelo.setText("");
        txtAño.setText("");
        txtKilometraje.setText("");
        txtTipo.setText("");

        chkEstado.setSelected(false);
        tblVehiculos.clearSelection();
        filaSeleccionada = -1;
        txtPlaca.requestFocus();
    }

    private boolean validarCampos() {

    if (!txtPlaca.getText().trim().matches("[A-Za-z0-9]+")) {
        JOptionPane.showMessageDialog(this,
                "La placa debe contener solo letras y números.");
        txtPlaca.requestFocus();
        return false;
    }

    if (!txtMarca.getText().trim().matches("[\\p{L}0-9 -]+")) {
        JOptionPane.showMessageDialog(this,
                "Ingrese una marca válida.");
        txtMarca.requestFocus();
        return false;
    }

    if (!txtModelo.getText().trim().matches("[\\p{L}0-9 .-]+")) {
        JOptionPane.showMessageDialog(this,
                "Ingrese un modelo válido.");
        txtModelo.requestFocus();
        return false;
    }

    if (!txtAño.getText().trim().matches("[0-9]{4}")) {
        JOptionPane.showMessageDialog(this,
                "El año debe contener cuatro números.");
        txtAño.requestFocus();
        return false;
    }

    int anio = Integer.parseInt(txtAño.getText().trim());

    if (anio < 1886 || anio > java.time.Year.now().getValue() + 1) {
        JOptionPane.showMessageDialog(this,
                "Ingrese un año válido.");
        txtAño.requestFocus();
        return false;
    }

    if (!txtKilometraje.getText().trim().matches("[0-9]+(\\.[0-9]+)?")) {
        JOptionPane.showMessageDialog(this,
                "Ingrese un kilometraje válido, sin valores negativos.");
        txtKilometraje.requestFocus();
        return false;
    }

    if (!Double.isFinite(Double.parseDouble(txtKilometraje.getText().trim()))) {
        JOptionPane.showMessageDialog(this,
                "El kilometraje está fuera del rango permitido.");
        txtKilometraje.requestFocus();
        return false;
    }

    if (!txtTipo.getText().trim().matches("[\\p{L} ]+")) {
        JOptionPane.showMessageDialog(this,
                "El tipo debe contener solo letras.");
        txtTipo.requestFocus();
        return false;
    }

    return true;
}

    private Vehiculo obtenerDesdeControles() {
        Vehiculo vehiculo = new Vehiculo();

        vehiculo.setPlaca(txtPlaca.getText().trim());
        vehiculo.setMarca(txtMarca.getText().trim());
        vehiculo.setModelo(txtModelo.getText().trim());
        vehiculo.setAnio(Integer.parseInt(txtAño.getText().trim()));
        vehiculo.setKilometraje(Double.parseDouble(txtKilometraje.getText().trim()));
        vehiculo.setTipo(txtTipo.getText().trim());
        vehiculo.setEstado(chkEstado.isSelected());

        return vehiculo;
    }

    public GestionVehiculos(String rol) {
        initComponents();
        this.rol = rol;
        setLocationRelativeTo(null);
        configurarTabla();
        cargarTabla();
        limpiarFormulario();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblGestionVehiculos = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblVehiculos = new javax.swing.JTable();
        lblLogo = new javax.swing.JLabel();
        lblTitulo = new javax.swing.JLabel();
        pnlInfoVehiculos = new javax.swing.JPanel();
        lblMarca = new javax.swing.JLabel();
        txtPlaca = new javax.swing.JTextField();
        txtMarca = new javax.swing.JTextField();
        lblPlaca = new javax.swing.JLabel();
        lblModelo = new javax.swing.JLabel();
        txtModelo = new javax.swing.JTextField();
        lblAño = new javax.swing.JLabel();
        txtAño = new javax.swing.JTextField();
        lblKilometraje = new javax.swing.JLabel();
        txtKilometraje = new javax.swing.JTextField();
        lblTipo = new javax.swing.JLabel();
        txtTipo = new javax.swing.JTextField();
        lblEstado = new javax.swing.JLabel();
        chkEstado = new javax.swing.JCheckBox();
        pnlBotones = new javax.swing.JPanel();
        btnEditar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lblGestionVehiculos.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblGestionVehiculos.setText("GESTION DE VEHICULOS");

        tblVehiculos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Placa", "Marca", "Modelo", "Año", "Kilometraje", "Tipo", "Estado"
            }
        ));
        tblVehiculos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblVehiculosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblVehiculos);

        lblLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/logo_fourth_100x70.png"))); // NOI18N

        lblTitulo.setText("TALLER AUTOMOTRIZ GRUPO FOURTH");

        pnlInfoVehiculos.setBorder(javax.swing.BorderFactory.createTitledBorder("Gestion de Vehiculos"));

        lblMarca.setText("Marca:");

        txtPlaca.addActionListener(this::txtPlacaActionPerformed);

        lblPlaca.setText("Placa:");

        lblModelo.setText("Modelo:");

        lblAño.setText("Año:");

        lblKilometraje.setText("Kilometraje:");

        lblTipo.setText("Tipo:");

        lblEstado.setText("Estado:");

        chkEstado.setText("Activo");
        chkEstado.addActionListener(this::chkEstadoActionPerformed);

        javax.swing.GroupLayout pnlInfoVehiculosLayout = new javax.swing.GroupLayout(pnlInfoVehiculos);
        pnlInfoVehiculos.setLayout(pnlInfoVehiculosLayout);
        pnlInfoVehiculosLayout.setHorizontalGroup(
            pnlInfoVehiculosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInfoVehiculosLayout.createSequentialGroup()
                .addGroup(pnlInfoVehiculosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlInfoVehiculosLayout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addGroup(pnlInfoVehiculosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblPlaca, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblAño, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblModelo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblMarca, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnlInfoVehiculosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtPlaca)
                            .addComponent(txtModelo)
                            .addComponent(txtAño)
                            .addComponent(txtMarca)))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlInfoVehiculosLayout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addGroup(pnlInfoVehiculosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblTipo)
                            .addComponent(lblKilometraje))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnlInfoVehiculosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlInfoVehiculosLayout.createSequentialGroup()
                                .addComponent(lblEstado)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(chkEstado)
                                .addGap(0, 539, Short.MAX_VALUE))
                            .addComponent(txtKilometraje)
                            .addComponent(txtTipo))))
                .addGap(17, 17, 17))
        );
        pnlInfoVehiculosLayout.setVerticalGroup(
            pnlInfoVehiculosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInfoVehiculosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlInfoVehiculosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtPlaca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblPlaca))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlInfoVehiculosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtModelo, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblModelo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlInfoVehiculosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblAño)
                    .addComponent(txtAño, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlInfoVehiculosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMarca)
                    .addComponent(txtMarca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlInfoVehiculosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtKilometraje, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblKilometraje))
                .addGap(18, 18, 18)
                .addGroup(pnlInfoVehiculosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTipo)
                    .addComponent(txtTipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnlInfoVehiculosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblEstado)
                    .addComponent(chkEstado))
                .addGap(120, 120, 120))
        );

        btnEditar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/actualizar.png"))); // NOI18N
        btnEditar.setText("EDITAR");
        btnEditar.addActionListener(this::btnEditarActionPerformed);

        btnEliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/eliminar.png"))); // NOI18N
        btnEliminar.setText("ELIMINAR");
        btnEliminar.addActionListener(this::btnEliminarActionPerformed);

        btnBuscar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/consultas.png"))); // NOI18N
        btnBuscar.setText("BUSCAR");
        btnBuscar.addActionListener(this::btnBuscarActionPerformed);

        btnLimpiar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/limpiar.png"))); // NOI18N
        btnLimpiar.setText("LIMPIAR");
        btnLimpiar.addActionListener(this::btnLimpiarActionPerformed);

        btnVolver.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/cerrar.png"))); // NOI18N
        btnVolver.setText("VOLVER");
        btnVolver.addActionListener(this::btnVolverActionPerformed);

        btnGuardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/guardar.png"))); // NOI18N
        btnGuardar.setText("GUARDAR");
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);

        javax.swing.GroupLayout pnlBotonesLayout = new javax.swing.GroupLayout(pnlBotones);
        pnlBotones.setLayout(pnlBotonesLayout);
        pnlBotonesLayout.setHorizontalGroup(
            pnlBotonesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBotonesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnGuardar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnEditar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnEliminar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnBuscar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnLimpiar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnVolver)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlBotonesLayout.setVerticalGroup(
            pnlBotonesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBotonesLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(pnlBotonesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardar)
                    .addComponent(btnLimpiar)
                    .addComponent(btnEditar)
                    .addComponent(btnEliminar)
                    .addComponent(btnBuscar)
                    .addComponent(btnVolver))
                .addContainerGap(23, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(63, 63, 63)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(pnlInfoVehiculos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pnlBotones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(230, 230, 230)
                        .addComponent(lblLogo)
                        .addGap(66, 66, 66)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblGestionVehiculos, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblTitulo)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 758, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)))
                .addContainerGap(86, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addComponent(lblTitulo)
                        .addGap(18, 18, 18)
                        .addComponent(lblGestionVehiculos)))
                .addGap(18, 18, 18)
                .addComponent(pnlInfoVehiculos, javax.swing.GroupLayout.PREFERRED_SIZE, 249, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(pnlBotones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 314, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(128, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtPlacaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPlacaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPlacaActionPerformed

    private void chkEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkEstadoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_chkEstadoActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        if (!validarCampos()) {
            return;
        }

        Vehiculo vehiculo = obtenerDesdeControles();

        if (vehiculoDAO.existe(vehiculo.getPlaca())) {
            JOptionPane.showMessageDialog(this,
                    "Ya existe un vehículo con esa placa.");
            return;
        }

        if (vehiculoDAO.insertar(vehiculo)) {
            cargarTabla();
            limpiarFormulario();
            JOptionPane.showMessageDialog(this,
                    "Vehículo guardado correctamente.");
        } else {
            JOptionPane.showMessageDialog(this,
                    "No se pudo guardar el vehículo en la base de datos.");
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiarFormulario();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        String placa = txtPlaca.getText().trim();

        if (placa.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Ingrese la placa.");
            return;
        }

        for (int i = 0; i < listaVehiculos.size(); i++) {
            Vehiculo vehiculo = listaVehiculos.get(i);

            if (vehiculo.getPlaca().equalsIgnoreCase(placa)) {
                tblVehiculos.setRowSelectionInterval(i, i);
                filaSeleccionada = i;

                txtPlaca.setText(vehiculo.getPlaca());
                txtMarca.setText(vehiculo.getMarca());
                txtModelo.setText(vehiculo.getModelo());
                txtAño.setText(String.valueOf(vehiculo.getAnio()));
                txtKilometraje.setText(String.valueOf(vehiculo.getKilometraje()));
                txtTipo.setText(vehiculo.getTipo());
                chkEstado.setSelected(vehiculo.isEstado());
                return;
            }
        }

        JOptionPane.showMessageDialog(this,
                "Vehículo no encontrado.");
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un vehículo para editar.");
            return;
        }

        if (!validarCampos()) {
            return;
        }

        Vehiculo actual = listaVehiculos.get(filaSeleccionada);
        String placaOriginal = actual.getPlaca();

        actual.setMarca(txtMarca.getText().trim());
        actual.setModelo(txtModelo.getText().trim());
        actual.setAnio(Integer.parseInt(txtAño.getText().trim()));
        actual.setKilometraje(Double.parseDouble(txtKilometraje.getText().trim()));
        actual.setTipo(txtTipo.getText().trim());
        actual.setEstado(chkEstado.isSelected());

        if (vehiculoDAO.actualizar(placaOriginal, actual)) {
            cargarTabla();
            limpiarFormulario();
            JOptionPane.showMessageDialog(this,
                    "Vehículo actualizado correctamente.");
        } else {
            JOptionPane.showMessageDialog(this,
                    "No se pudo actualizar el vehículo en la base de datos.");
        }
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        if (filaSeleccionada < 0) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un vehículo de la tabla.");
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Eliminar el vehículo seleccionado?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        String placa = listaVehiculos.get(filaSeleccionada).getPlaca();

        if (vehiculoDAO.eliminar(placa)) {
            cargarTabla();
            limpiarFormulario();
            JOptionPane.showMessageDialog(this,
                    "Vehículo eliminado correctamente.");
        } else {
            JOptionPane.showMessageDialog(this,
                    "No se pudo eliminar el vehículo. "
                    + "Puede tener citas, servicios u órdenes asociadas.");
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        dispose();


    }//GEN-LAST:event_btnVolverActionPerformed

    private void tblVehiculosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblVehiculosMouseClicked

        filaSeleccionada = tblVehiculos.getSelectedRow();

        if (filaSeleccionada < 0) {
            return;
        }

        Vehiculo vehiculo = listaVehiculos.get(filaSeleccionada);

        txtPlaca.setText(vehiculo.getPlaca());
        txtMarca.setText(vehiculo.getMarca());
        txtModelo.setText(vehiculo.getModelo());
        txtAño.setText(String.valueOf(vehiculo.getAnio()));
        txtKilometraje.setText(String.valueOf(vehiculo.getKilometraje()));
        txtTipo.setText(vehiculo.getTipo());
        chkEstado.setSelected(vehiculo.isEstado());
    }//GEN-LAST:event_tblVehiculosMouseClicked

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new GestionVehiculos().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JCheckBox chkEstado;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAño;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblGestionVehiculos;
    private javax.swing.JLabel lblKilometraje;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblMarca;
    private javax.swing.JLabel lblModelo;
    private javax.swing.JLabel lblPlaca;
    private javax.swing.JLabel lblTipo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlBotones;
    private javax.swing.JPanel pnlInfoVehiculos;
    private javax.swing.JTable tblVehiculos;
    private javax.swing.JTextField txtAño;
    private javax.swing.JTextField txtKilometraje;
    private javax.swing.JTextField txtMarca;
    private javax.swing.JTextField txtModelo;
    private javax.swing.JTextField txtPlaca;
    private javax.swing.JTextField txtTipo;
    // End of variables declaration//GEN-END:variables
}
