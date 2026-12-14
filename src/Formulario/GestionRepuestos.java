/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Formulario;

import dao.RepuestoDAO;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import modelo.Repuesto;

/**
 *
 * @author crist
 */
public class GestionRepuestos extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(GestionRepuestos.class.getName());

    /**
     * Creates new form GestionRepuestos
     */
    private String rol;
    private int filaSeleccionada = -1;
    private final RepuestoDAO repuestoDAO = new RepuestoDAO();
    private ArrayList<Repuesto> listaRepuestos = new ArrayList<>();

    public GestionRepuestos() {
        initComponents();
        setLocationRelativeTo(null);
        configurarTabla();
        cargarTabla();
        limpiarFormulario();
    }

    public GestionRepuestos(String rol) {
        this();
        this.rol = rol;
    }

    private void configurarTabla() {
        tblRepuestos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    private void cargarTabla() {
        DefaultTableModel modelo = (DefaultTableModel) tblRepuestos.getModel();
        modelo.setRowCount(0);

        listaRepuestos = repuestoDAO.listar();

        for (Repuesto repuesto : listaRepuestos) {
            modelo.addRow(new Object[]{
                repuesto.getCodigo(),
                repuesto.getNombre(),
                repuesto.getDescripcion(),
                repuesto.getPrecio(),
                repuesto.getCantidad(),
                repuesto.isEstado() ? "Activo" : "Inactivo"
            });
        }
    }

    private void mostrarEnControles(Repuesto repuesto) {
        txtCodigo.setText(String.valueOf(repuesto.getCodigo()));
        txtNombre.setText(repuesto.getNombre());
        txtDescripcion.setText(repuesto.getDescripcion());
        txtPrecio.setText(String.valueOf(repuesto.getPrecio()));
        txtCantidad.setText(String.valueOf(repuesto.getCantidad()));
        chkEstado.setSelected(repuesto.isEstado());
    }

    private void limpiarFormulario() {
        txtCodigo.setText("");
        txtNombre.setText("");
        txtDescripcion.setText("");
        txtPrecio.setText("");
        txtCantidad.setText("");
        chkEstado.setSelected(true);

        tblRepuestos.clearSelection();
        filaSeleccionada = -1;
        txtCodigo.requestFocus();
    }

    private boolean validarCampos() {

    if (!txtCodigo.getText().trim().matches("[0-9]+")) {
        JOptionPane.showMessageDialog(this,
                "El código debe contener solo números.");
        txtCodigo.requestFocus();
        return false;
    }

    if (!txtNombre.getText().trim().matches("[\\p{L}0-9 .-]+")) {
        JOptionPane.showMessageDialog(this,
                "Ingrese un nombre válido.");
        txtNombre.requestFocus();
        return false;
    }

    if (!txtDescripcion.getText().trim().matches(
            "[\\p{L}0-9 ,.;:()/-]+")) {

        JOptionPane.showMessageDialog(this,
                "Ingrese una descripción válida.");
        txtDescripcion.requestFocus();
        return false;
    }

    if (!txtPrecio.getText().trim().matches("[0-9]+(\\.[0-9]+)?")) {
        JOptionPane.showMessageDialog(this,
                "Ingrese un precio válido.");
        txtPrecio.requestFocus();
        return false;
    }

    if (!txtCantidad.getText().trim().matches("[0-9]+")) {
        JOptionPane.showMessageDialog(this,
                "La cantidad debe contener solo números.");
        txtCantidad.requestFocus();
        return false;
    }

    try {
        int codigo = Integer.parseInt(txtCodigo.getText().trim());
        double precio = Double.parseDouble(txtPrecio.getText().trim());
        int cantidad = Integer.parseInt(txtCantidad.getText().trim());

        if (codigo <= 0) {
            JOptionPane.showMessageDialog(this,
                    "El código debe ser mayor a cero.");
            txtCodigo.requestFocus();
            return false;
        }

        if (precio <= 0 || !Double.isFinite(precio)) {
            JOptionPane.showMessageDialog(this,
                    "El precio debe ser positivo y válido.");
            txtPrecio.requestFocus();
            return false;
        }

        if (cantidad < 0) {
            JOptionPane.showMessageDialog(this,
                    "La cantidad no puede ser negativa.");
            txtCantidad.requestFocus();
            return false;
        }

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this,
                "Ingrese valores numéricos válidos.");
        return false;
    }

    return true;
}

    private Repuesto obtenerDesdeControles() {
        return new Repuesto(
                Integer.parseInt(txtCodigo.getText().trim()),
                txtNombre.getText().trim(),
                txtDescripcion.getText().trim(),
                Double.parseDouble(txtPrecio.getText().trim()),
                Integer.parseInt(txtCantidad.getText().trim()),
                chkEstado.isSelected());
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblLogo = new javax.swing.JLabel();
        lblTitulo = new javax.swing.JLabel();
        pnlInfoRepuestos = new javax.swing.JPanel();
        lblCodigo = new javax.swing.JLabel();
        lblPrecio = new javax.swing.JLabel();
        lblNombre = new javax.swing.JLabel();
        lblDescripcion = new javax.swing.JLabel();
        lblCantidad = new javax.swing.JLabel();
        lblEstado = new javax.swing.JLabel();
        txtPrecio = new javax.swing.JTextField();
        txtCodigo = new javax.swing.JTextField();
        txtDescripcion = new javax.swing.JTextField();
        txtNombre = new javax.swing.JTextField();
        txtCantidad = new javax.swing.JTextField();
        chkEstado = new javax.swing.JCheckBox();
        pnlAcciones = new javax.swing.JPanel();
        btnLimpiar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblRepuestos = new javax.swing.JTable();
        lblOrdenesRepuesto = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lblLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/logo_fourth_100x70.png"))); // NOI18N

        lblTitulo.setText("TALLER AUTOMOTRIZ GRUPO FOURTH");

        pnlInfoRepuestos.setBorder(javax.swing.BorderFactory.createTitledBorder("Informacion de Repuestos"));

        lblCodigo.setText("Codigo");

        lblPrecio.setText("Precio");

        lblNombre.setText("Nombre");

        lblDescripcion.setText("Descripcion");

        lblCantidad.setText("Cantidad");

        lblEstado.setText("Estado");

        txtCodigo.addActionListener(this::txtCodigoActionPerformed);

        chkEstado.setText("Activo");
        chkEstado.addActionListener(this::chkEstadoActionPerformed);

        javax.swing.GroupLayout pnlInfoRepuestosLayout = new javax.swing.GroupLayout(pnlInfoRepuestos);
        pnlInfoRepuestos.setLayout(pnlInfoRepuestosLayout);
        pnlInfoRepuestosLayout.setHorizontalGroup(
            pnlInfoRepuestosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInfoRepuestosLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(pnlInfoRepuestosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlInfoRepuestosLayout.createSequentialGroup()
                        .addComponent(lblEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(95, 95, 95)
                        .addComponent(chkEstado)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlInfoRepuestosLayout.createSequentialGroup()
                        .addGroup(pnlInfoRepuestosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlInfoRepuestosLayout.createSequentialGroup()
                                .addGroup(pnlInfoRepuestosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(pnlInfoRepuestosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(lblDescripcion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(lblCodigo, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(lblNombre, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addComponent(lblPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(39, 39, 39))
                            .addGroup(pnlInfoRepuestosLayout.createSequentialGroup()
                                .addComponent(lblCantidad, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(8, 8, 8)))
                        .addGroup(pnlInfoRepuestosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 442, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(pnlInfoRepuestosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtPrecio)
                                .addComponent(txtCodigo)
                                .addComponent(txtDescripcion)
                                .addComponent(txtNombre, javax.swing.GroupLayout.Alignment.TRAILING)))))
                .addContainerGap(317, Short.MAX_VALUE))
        );
        pnlInfoRepuestosLayout.setVerticalGroup(
            pnlInfoRepuestosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInfoRepuestosLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(pnlInfoRepuestosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnlInfoRepuestosLayout.createSequentialGroup()
                        .addGroup(pnlInfoRepuestosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblCodigo)
                            .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addComponent(lblNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblDescripcion)
                        .addGap(34, 34, 34))
                    .addGroup(pnlInfoRepuestosLayout.createSequentialGroup()
                        .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(7, 7, 7)))
                .addGroup(pnlInfoRepuestosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblPrecio))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlInfoRepuestosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlInfoRepuestosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblEstado)
                    .addComponent(chkEstado))
                .addContainerGap(19, Short.MAX_VALUE))
        );

        btnLimpiar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/limpiar.png"))); // NOI18N
        btnLimpiar.setText("LIMPIAR");
        btnLimpiar.addActionListener(this::btnLimpiarActionPerformed);

        btnEditar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/actualizar.png"))); // NOI18N
        btnEditar.setText("EDITAR");
        btnEditar.addActionListener(this::btnEditarActionPerformed);

        btnGuardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/guardar.png"))); // NOI18N
        btnGuardar.setText("GUARDAR");
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);

        btnBuscar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/consultas.png"))); // NOI18N
        btnBuscar.setText("BUSCAR");
        btnBuscar.addActionListener(this::btnBuscarActionPerformed);

        btnVolver.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/cerrar.png"))); // NOI18N
        btnVolver.setText("VOLVER");
        btnVolver.addActionListener(this::btnVolverActionPerformed);

        btnEliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/eliminar.png"))); // NOI18N
        btnEliminar.setText("ELIMINAR");
        btnEliminar.addActionListener(this::btnEliminarActionPerformed);

        javax.swing.GroupLayout pnlAccionesLayout = new javax.swing.GroupLayout(pnlAcciones);
        pnlAcciones.setLayout(pnlAccionesLayout);
        pnlAccionesLayout.setHorizontalGroup(
            pnlAccionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAccionesLayout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(btnGuardar)
                .addGap(18, 18, 18)
                .addComponent(btnLimpiar)
                .addGap(18, 18, 18)
                .addComponent(btnEditar)
                .addGap(18, 18, 18)
                .addComponent(btnBuscar)
                .addGap(18, 18, 18)
                .addComponent(btnVolver)
                .addGap(18, 18, 18)
                .addComponent(btnEliminar)
                .addContainerGap(24, Short.MAX_VALUE))
        );
        pnlAccionesLayout.setVerticalGroup(
            pnlAccionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAccionesLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlAccionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnLimpiar)
                    .addComponent(btnEditar)
                    .addComponent(btnGuardar)
                    .addComponent(btnBuscar)
                    .addComponent(btnVolver)
                    .addComponent(btnEliminar))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        tblRepuestos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Codigo", "Nombre", "Descripcion", "Precio", "Cantidad", "Estado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblRepuestos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblRepuestosMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(tblRepuestos);

        lblOrdenesRepuesto.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblOrdenesRepuesto.setText("ORDENES DE REPUESTOS");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(206, 206, 206)
                        .addComponent(lblLogo)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(60, 60, 60)
                                .addComponent(lblTitulo))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(51, 51, 51)
                                .addComponent(lblOrdenesRepuesto, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(pnlAcciones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 825, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(pnlInfoRepuestos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(lblTitulo)
                        .addGap(18, 18, 18)
                        .addComponent(lblOrdenesRepuesto))
                    .addComponent(lblLogo))
                .addGap(48, 48, 48)
                .addComponent(pnlInfoRepuestos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnlAcciones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 278, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(130, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtCodigoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCodigoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCodigoActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiarFormulario();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        if (filaSeleccionada < 0) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un repuesto de la tabla.");
            return;
        }

        if (!validarCampos()) {
            return;
        }

        int codigoOriginal = listaRepuestos.get(filaSeleccionada).getCodigo();
        Repuesto repuesto = obtenerDesdeControles();

        if (repuesto.getCodigo() != codigoOriginal
                && repuestoDAO.existe(repuesto.getCodigo())) {
            JOptionPane.showMessageDialog(this,
                    "Ya existe un repuesto con ese código.");
            txtCodigo.requestFocus();
            return;
        }

        if (repuestoDAO.actualizar(codigoOriginal, repuesto)) {
            cargarTabla();
            limpiarFormulario();
            JOptionPane.showMessageDialog(this,
                    "Repuesto actualizado correctamente.");
        } else {
            JOptionPane.showMessageDialog(this,
                    "No se pudo actualizar el repuesto. "
                    + "Si cambió el código, puede estar usado en una orden.");
        }
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        if (!validarCampos()) {
            return;
        }

        Repuesto nuevo = obtenerDesdeControles();

        if (repuestoDAO.existe(nuevo.getCodigo())) {
            JOptionPane.showMessageDialog(this,
                    "Ya existe un repuesto con ese código.");
            txtCodigo.requestFocus();
            return;
        }

        if (repuestoDAO.insertar(nuevo)) {
            cargarTabla();
            limpiarFormulario();
            JOptionPane.showMessageDialog(this,
                    "Repuesto guardado correctamente.");
        } else {
            JOptionPane.showMessageDialog(this,
                    "No se pudo guardar el repuesto en la base de datos.");
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        if (txtCodigo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Ingrese el código del repuesto.");
            txtCodigo.requestFocus();
            return;
        }

        int codigo;

        try {
            codigo = Integer.parseInt(txtCodigo.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "El código debe ser numérico.");
            return;
        }

        for (int i = 0; i < listaRepuestos.size(); i++) {
            Repuesto repuesto = listaRepuestos.get(i);

            if (repuesto.getCodigo() == codigo) {
                tblRepuestos.setRowSelectionInterval(i, i);
                filaSeleccionada = i;
                mostrarEnControles(repuesto);
                return;
            }
        }

        JOptionPane.showMessageDialog(this,
                "No se encontró un repuesto con ese código.");
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        dispose();
    }//GEN-LAST:event_btnVolverActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        if (filaSeleccionada < 0) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un repuesto de la tabla.");
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Desea eliminar el repuesto seleccionado?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        int codigo = listaRepuestos.get(filaSeleccionada).getCodigo();

        if (repuestoDAO.eliminar(codigo)) {
            cargarTabla();
            limpiarFormulario();
            JOptionPane.showMessageDialog(this,
                    "Repuesto eliminado correctamente.");
        } else {
            JOptionPane.showMessageDialog(this,
                    "No se pudo eliminar el repuesto. "
                    + "Puede estar incluido en una orden de servicio.");
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void tblRepuestosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblRepuestosMouseClicked
        int vista = tblRepuestos.getSelectedRow();

        if (vista < 0) {
            return;
        }

        filaSeleccionada = tblRepuestos.convertRowIndexToModel(vista);
        mostrarEnControles(listaRepuestos.get(filaSeleccionada));
    }//GEN-LAST:event_tblRepuestosMouseClicked

    private void chkEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkEstadoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_chkEstadoActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new GestionRepuestos().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JCheckBox chkEstado;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblCantidad;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblDescripcion;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblOrdenesRepuesto;
    private javax.swing.JLabel lblPrecio;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlAcciones;
    private javax.swing.JPanel pnlInfoRepuestos;
    private javax.swing.JTable tblRepuestos;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtDescripcion;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtPrecio;
    // End of variables declaration//GEN-END:variables
}
