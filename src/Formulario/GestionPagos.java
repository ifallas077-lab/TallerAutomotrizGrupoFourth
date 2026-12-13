/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Formulario;

import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import modelo.Pago;
import dao.PagoDAO;
import modelo.Usuario;
import modelo.OrdenServicio;
import java.util.ArrayList;
/**
 *
 * @author crist
 */
public class GestionPagos extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(GestionPagos.class.getName());
    
    private PagoDAO pagoDAO = new PagoDAO();

    private ArrayList<Usuario> usuarios = new ArrayList<>();

    private int codigoSeleccionado = -1;
    /**
     * Creates new form GestionPagos
     */
public GestionPagos() {
    initComponents();
    setLocationRelativeTo(null);
    configurarTabla();
    configurarCombos();
    cargarTabla();
    limpiarFormulario();
}
public GestionPagos(String rol) {
    this();
    this.rol = rol;
}

private void configurarTabla() {
    tblPagos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
}

    private void cargarTabla() {

        DefaultTableModel modelo
                = (DefaultTableModel) tblPagos.getModel();

        modelo.setRowCount(0);

        ArrayList<Pago> lista = pagoDAO.listar();

        for (Pago pago : lista) {

            modelo.addRow(new Object[]{
                pago.getCodigo(),
                pago.getOrden().getCodigo(),
                pago.getFecha(),
                pago.getMonto(),
                pago.getMetodoPago(),
                pago.getUsuarioRegistro().getNombreUsuario()
            });
        }
    }

private void limpiarFormulario() {
    txtCodigo.setText("");
    txtOrdenServicio.setText("");
    txtFechaPago.setText("");
    txtMonto.setText("");
    cmbMetodoPago.setSelectedIndex(-1);
    cmbUsuarioRegistro.setSelectedIndex(-1);
    tblPagos.clearSelection();
    filaSeleccionada = -1;
    txtCodigo.requestFocus();
    codigoSeleccionado = -1;
    tblPagos.clearSelection();
}
private boolean validarCampos() {
    if (txtCodigo.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Ingrese el código.");
        txtCodigo.requestFocus();
        return false;
    }

    if (txtOrdenServicio.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Ingrese la orden de servicio.");
        txtOrdenServicio.requestFocus();
        return false;
    }

    if (txtFechaPago.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Ingrese la fecha de pago.");
        txtFechaPago.requestFocus();
        return false;
    }

    if (txtMonto.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Ingrese el monto.");
        txtMonto.requestFocus();
        return false;
    }

    if (cmbMetodoPago.getSelectedIndex() < 0) {
        JOptionPane.showMessageDialog(this, "Seleccione el método de pago.");
        return false;
    }

    if (cmbUsuarioRegistro.getSelectedIndex() < 0) {
        JOptionPane.showMessageDialog(this, "Seleccione el usuario.");
        return false;
    }

    try {
        Integer.parseInt(txtCodigo.getText().trim());
        Integer.parseInt(txtOrdenServicio.getText().trim());
        Double.parseDouble(txtMonto.getText().trim());
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this,
                "El código, la orden y el monto deben ser numéricos.");
        return false;
    }

    return true;
}
    private Pago obtenerPago() {

        int codigo = Integer.parseInt(txtCodigo.getText().trim());

        int codigoOrden = Integer.parseInt(
                txtOrdenServicio.getText().trim());

        String fecha = txtFechaPago.getText().trim();

        double monto = Double.parseDouble(
                txtMonto.getText().trim());

        String metodo = cmbMetodoPago.getSelectedItem().toString();

        Usuario usuario = usuarios.get(
                cmbUsuarioRegistro.getSelectedIndex());

        OrdenServicio orden = new OrdenServicio(
                codigoOrden, null, null, null, "", "", "", 0);

        Pago pago = new Pago(
                codigo, orden, fecha, monto, metodo, usuario);

        return pago;
    }

private void configurarCombos() {

    cmbMetodoPago.removeAllItems();

    cmbMetodoPago.addItem("Efectivo");
    cmbMetodoPago.addItem("Tarjeta");
    cmbMetodoPago.addItem("SINPE Móvil");
    cmbMetodoPago.addItem("Transferencia");

    cmbUsuarioRegistro.removeAllItems();

    usuarios = pagoDAO.listarUsuarios();

    for (Usuario usuario : usuarios) {

        cmbUsuarioRegistro.addItem(usuario.getNombreUsuario());

    }
}

    
    private String rol;
private int filaSeleccionada = -1;

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblLogo = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblPagos = new javax.swing.JTable();
        lblTitulo = new javax.swing.JLabel();
        pnlInfoPagos = new javax.swing.JPanel();
        lblCodigo = new javax.swing.JLabel();
        lblMonto = new javax.swing.JLabel();
        lblOrdenServicio = new javax.swing.JLabel();
        lblFechaPago = new javax.swing.JLabel();
        lblMetodoPago = new javax.swing.JLabel();
        lblUsuarioRegistro = new javax.swing.JLabel();
        txtMonto = new javax.swing.JTextField();
        txtCodigo = new javax.swing.JTextField();
        txtFechaPago = new javax.swing.JTextField();
        txtOrdenServicio = new javax.swing.JTextField();
        cmbMetodoPago = new javax.swing.JComboBox<>();
        cmbUsuarioRegistro = new javax.swing.JComboBox<>();
        pnlAcciones = new javax.swing.JPanel();
        btnLimpiar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        lblOrdenesPagos = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lblLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/logo_fourth_100x70.png"))); // NOI18N

        tblPagos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Codigo", "Orden de Servicio", "Fecha de Pago", "Monto", "Metodo de pago", "Usuario de Registro"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblPagos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblPagosMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(tblPagos);

        lblTitulo.setText("TALLER AUTOMOTRIZ GRUPO FOURTH");

        pnlInfoPagos.setBorder(javax.swing.BorderFactory.createTitledBorder("Informacion de Pagos"));

        lblCodigo.setText("Codigo");

        lblMonto.setText("Monto");

        lblOrdenServicio.setText("Orden de servicio");

        lblFechaPago.setText("Fecha de pago");

        lblMetodoPago.setText("Metodo de pago");

        lblUsuarioRegistro.setText("Usuario de registro");

        txtCodigo.addActionListener(this::txtCodigoActionPerformed);

        cmbMetodoPago.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbMetodoPago.addActionListener(this::cmbMetodoPagoActionPerformed);

        cmbUsuarioRegistro.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        javax.swing.GroupLayout pnlInfoPagosLayout = new javax.swing.GroupLayout(pnlInfoPagos);
        pnlInfoPagos.setLayout(pnlInfoPagosLayout);
        pnlInfoPagosLayout.setHorizontalGroup(
            pnlInfoPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInfoPagosLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(pnlInfoPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlInfoPagosLayout.createSequentialGroup()
                        .addGroup(pnlInfoPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(lblFechaPago, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblCodigo, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblOrdenServicio, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(51, 51, 51)
                        .addGroup(pnlInfoPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtOrdenServicio, javax.swing.GroupLayout.DEFAULT_SIZE, 446, Short.MAX_VALUE)
                            .addComponent(txtFechaPago)
                            .addComponent(cmbMetodoPago, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbUsuarioRegistro, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtCodigo)
                            .addComponent(txtMonto)))
                    .addComponent(lblMonto, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblUsuarioRegistro, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblMetodoPago, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlInfoPagosLayout.setVerticalGroup(
            pnlInfoPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInfoPagosLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(pnlInfoPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCodigo)
                    .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(9, 9, 9)
                .addGroup(pnlInfoPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblOrdenServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtOrdenServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlInfoPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlInfoPagosLayout.createSequentialGroup()
                        .addComponent(lblFechaPago)
                        .addGap(34, 34, 34))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlInfoPagosLayout.createSequentialGroup()
                        .addComponent(txtFechaPago, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                .addGroup(pnlInfoPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblMonto)
                    .addComponent(txtMonto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlInfoPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cmbMetodoPago, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblMetodoPago, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlInfoPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblUsuarioRegistro)
                    .addComponent(cmbUsuarioRegistro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                .addGap(17, 17, 17)
                .addComponent(btnGuardar)
                .addGap(27, 27, 27)
                .addComponent(btnLimpiar)
                .addGap(29, 29, 29)
                .addComponent(btnEditar)
                .addGap(26, 26, 26)
                .addComponent(btnBuscar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnVolver)
                .addGap(36, 36, 36)
                .addComponent(btnEliminar)
                .addGap(44, 44, 44))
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

        lblOrdenesPagos.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblOrdenesPagos.setText("ORDENES DE PAGOS");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(206, 206, 206)
                        .addComponent(lblLogo)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(60, 60, 60)
                                .addComponent(lblTitulo))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(46, 46, 46)
                                .addComponent(lblOrdenesPagos, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(pnlInfoPagos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(pnlAcciones, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 887, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(28, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblTitulo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblOrdenesPagos))
                    .addComponent(lblLogo))
                .addGap(42, 42, 42)
                .addComponent(pnlInfoPagos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(pnlAcciones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 278, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tblPagosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblPagosMouseClicked
  int fila = tblPagos.getSelectedRow();

        if (fila >= 0) {

            codigoSeleccionado = Integer.parseInt(
                    tblPagos.getValueAt(fila, 0).toString());

            txtCodigo.setText(tblPagos.getValueAt(fila, 0).toString());
            txtOrdenServicio.setText(tblPagos.getValueAt(fila, 1).toString());
            txtFechaPago.setText(tblPagos.getValueAt(fila, 2).toString());
            txtMonto.setText(tblPagos.getValueAt(fila, 3).toString());

            cmbMetodoPago.setSelectedItem(
                    tblPagos.getValueAt(fila, 4).toString());

            cmbUsuarioRegistro.setSelectedItem(
                    tblPagos.getValueAt(fila, 5).toString());
        } 
    }//GEN-LAST:event_tblPagosMouseClicked

    private void txtCodigoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCodigoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCodigoActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
    limpiarFormulario();

    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
         if (codigoSeleccionado == -1) {

            JOptionPane.showMessageDialog(this,
                    "Debe seleccionar un pago");

        } else if (validarCampos()) {

            Pago pago = obtenerPago();

            if (pago.getMonto() > 0) {

                if (pagoDAO.actualizar(codigoSeleccionado, pago)) {

                    JOptionPane.showMessageDialog(this,
                            "Pago actualizado correctamente");

                    cargarTabla();
                    limpiarFormulario();

                } else {

                    JOptionPane.showMessageDialog(this,
                            "No se pudo actualizar el pago");
                }

            } else {

                JOptionPane.showMessageDialog(this,
                        "El monto debe ser mayor a cero");
            }
        }
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        if (validarCampos()) {

            Pago pago = obtenerPago();

            if (pago.getMonto() > 0) {

                if (pagoDAO.insertar(pago)) {

                    JOptionPane.showMessageDialog(this,
                            "Pago guardado correctamente");

                    cargarTabla();
                    limpiarFormulario();

                } else {

                    JOptionPane.showMessageDialog(this,
                            "No se pudo guardar el pago");
                }

            } else {

                JOptionPane.showMessageDialog(this,
                        "El monto debe ser mayor a cero");
            }
        }

    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        if (txtCodigo.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Ingrese el codigo del pago");

        } else {

            try {

                int codigo = Integer.parseInt(txtCodigo.getText().trim());

                Pago pago = pagoDAO.buscar(codigo);

                if (pago != null) {

                    codigoSeleccionado = pago.getCodigo();

                    txtCodigo.setText(String.valueOf(pago.getCodigo()));

                    txtOrdenServicio.setText(
                            String.valueOf(pago.getOrden().getCodigo()));

                    txtFechaPago.setText(pago.getFecha());

                    txtMonto.setText(String.valueOf(pago.getMonto()));

                    cmbMetodoPago.setSelectedItem(pago.getMetodoPago());

                    cmbUsuarioRegistro.setSelectedItem(
                            pago.getUsuarioRegistro().getNombreUsuario());

                } else {

                    codigoSeleccionado = -1;

                    JOptionPane.showMessageDialog(this,
                            "Pago no encontrado");
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(this,
                        "Ingrese un codigo numerico");
            }
        }     
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
 dispose();
    }//GEN-LAST:event_btnVolverActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        if (codigoSeleccionado == -1) {

            JOptionPane.showMessageDialog(this,
                    "Debe seleccionar un pago");

        } else {

            int respuesta = JOptionPane.showConfirmDialog(this,
                    "¿Desea eliminar el pago?",
                    "Eliminar pago",
                    JOptionPane.YES_NO_OPTION);

            if (respuesta == JOptionPane.YES_OPTION) {

                if (pagoDAO.eliminar(codigoSeleccionado)) {

                    JOptionPane.showMessageDialog(this,
                            "Pago eliminado correctamente");

                    cargarTabla();
                    limpiarFormulario();

                } else {

                    JOptionPane.showMessageDialog(this,
                            "No se pudo eliminar el pago");
                }
            }
        } 
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void cmbMetodoPagoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbMetodoPagoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbMetodoPagoActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new GestionPagos().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JComboBox<String> cmbMetodoPago;
    private javax.swing.JComboBox<String> cmbUsuarioRegistro;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblFechaPago;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblMetodoPago;
    private javax.swing.JLabel lblMonto;
    private javax.swing.JLabel lblOrdenServicio;
    private javax.swing.JLabel lblOrdenesPagos;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblUsuarioRegistro;
    private javax.swing.JPanel pnlAcciones;
    private javax.swing.JPanel pnlInfoPagos;
    private javax.swing.JTable tblPagos;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtFechaPago;
    private javax.swing.JTextField txtMonto;
    private javax.swing.JTextField txtOrdenServicio;
    // End of variables declaration//GEN-END:variables
}
