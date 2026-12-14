/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Formulario;

import modelo.Cliente;
import modelo.ComparadorClientePorNombre;
import java.util.Collections;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import dao.ClienteDAO;

/**
 *
 * @author crist
 */

public class GestionClientes extends javax.swing.JFrame {

    private String rol;
    private int filaSeleccionada = -1;
    private final ClienteDAO clienteDAO = new ClienteDAO();
    private java.util.ArrayList<Cliente> clientesActuales = new java.util.ArrayList<>();
    private String cedulaOriginal = null;
    
    private void configurarTabla() {

    DefaultTableModel modelo = new DefaultTableModel(
        new Object[]{"Cédula", "Nombre", "Teléfono",
            "Correo", "Dirección", "Fecha de registro", "Estado"}, 0) {

        @Override
        public boolean isCellEditable(int fila, int columna) {
            return false;
        }
    };

    tablaClientes.setModel(modelo);

    tablaClientes.setSelectionMode(
            javax.swing.ListSelectionModel.SINGLE_SELECTION);

    tablaClientes.setAutoCreateRowSorter(false);
}

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(GestionClientes.class.getName());
    /**
     * Creates new form GestionClientes
     */
   public GestionClientes() {
    initComponents();
    setLocationRelativeTo(null);
    configurarTabla();
    cargarTabla();
    limpiarFormulario();
}

public GestionClientes(String rol) {
    initComponents();
    this.rol = rol;
    setLocationRelativeTo(null);
    configurarTabla();
    cargarTabla();
    limpiarFormulario();
}
 private void cargarTabla() {

    DefaultTableModel modelo =
            (DefaultTableModel) tablaClientes.getModel();

    modelo.setRowCount(0);

    clientesActuales = clienteDAO.listar();
    Collections.sort(clientesActuales, new ComparadorClientePorNombre());

    for (Cliente cliente : clientesActuales) {

        modelo.addRow(new Object[]{
            cliente.getCedula(),
            cliente.getNombre(),
            cliente.getTelefono(),
            cliente.getCorreo(),
            cliente.getDireccion(),
            cliente.getFechaRegistro(),
            cliente.isEstado() ? "Activo" : "Inactivo"
        });
    }
}

 private boolean validarCampos() {


    if (!txtCedula.getText().trim().matches("[0-9]+")) {
        JOptionPane.showMessageDialog(this,
                "La cédula debe contener solo números");
        txtCedula.requestFocus();
        return false;
    }

    if (!txtNombre.getText().trim().matches("[\\p{L} ]+")) {
        JOptionPane.showMessageDialog(this,
                "El nombre debe contener solo letras");
        txtNombre.requestFocus();
        return false;
    }

    if (!txtTelefono.getText().trim().matches("[0-9]{8}")) {
        JOptionPane.showMessageDialog(this,
                "El teléfono debe contener 8 números");
        txtTelefono.requestFocus();
        return false;
    }

    if (!txtCorreo.getText().trim().matches(
            "[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}")) {
        JOptionPane.showMessageDialog(this,
                "Ingrese un correo válido");
        txtCorreo.requestFocus();
        return false;
    }

    if (!txtDireccion.getText().trim().matches(
            "[\\p{L}0-9 ,.#/-]+")) {
        JOptionPane.showMessageDialog(this,
                "Ingrese una dirección válida");
        txtDireccion.requestFocus();
        return false;
    }

    if (!txtFechaRegistro.getText().trim().matches(
            "[0-9]{2}/[0-9]{2}/[0-9]{4}")) {
        JOptionPane.showMessageDialog(this,
                "Ingrese la fecha en formato dd/MM/yyyy");
        txtFechaRegistro.requestFocus();
        return false;
    }

    try {
        java.time.LocalDate.parse(
                txtFechaRegistro.getText().trim(),
                java.time.format.DateTimeFormatter
                        .ofPattern("dd/MM/uuuu")
                        .withResolverStyle(
                                java.time.format.ResolverStyle.STRICT));
    } catch (java.time.format.DateTimeParseException ex) {
        JOptionPane.showMessageDialog(this,
                "Ingrese una fecha válida");
        txtFechaRegistro.requestFocus();
        return false;
    }

    return true;
}

private void limpiarFormulario() {

    txtCedula.setText("");
    txtNombre.setText("");
    txtTelefono.setText("");
    txtCorreo.setText("");
    txtDireccion.setText("");
    txtFechaRegistro.setText("");

    chkEstado.setSelected(false);

    tablaClientes.clearSelection();
    filaSeleccionada = -1;
    cedulaOriginal = null;

    txtCedula.requestFocus();
}

  private Cliente obtenerDesdeControles() {

    Cliente cliente = new Cliente(
            txtCedula.getText().trim(),
            txtNombre.getText().trim(),
            txtTelefono.getText().trim(),
            txtCorreo.getText().trim(),
            txtDireccion.getText().trim(),
            txtFechaRegistro.getText().trim(),
            chkEstado.isSelected()
    );

    return cliente;
}

      /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        lblLogo = new javax.swing.JLabel();
        pnlInfoClientes = new javax.swing.JPanel();
        lblCedula = new javax.swing.JLabel();
        lblDireccion = new javax.swing.JLabel();
        lblNombre = new javax.swing.JLabel();
        lblFechaRegistro = new javax.swing.JLabel();
        lblTelefono = new javax.swing.JLabel();
        lblCorreo = new javax.swing.JLabel();
        txtCedula = new javax.swing.JTextField();
        txtNombre = new javax.swing.JTextField();
        txtTelefono = new javax.swing.JTextField();
        txtCorreo = new javax.swing.JTextField();
        txtDireccion = new javax.swing.JTextField();
        txtFechaRegistro = new javax.swing.JTextField();
        chkEstado = new javax.swing.JCheckBox();
        lblEstado = new javax.swing.JLabel();
        pnlBotones = new javax.swing.JPanel();
        btnGuardar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        lblTitulo = new javax.swing.JLabel();
        tblGestionClientes = new javax.swing.JScrollPane();
        tablaClientes = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(jTable1);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lblLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/logo_fourth_100x70.png"))); // NOI18N
        lblLogo.setMaximumSize(new java.awt.Dimension(100, 100));
        lblLogo.setMinimumSize(new java.awt.Dimension(100, 100));

        pnlInfoClientes.setBorder(javax.swing.BorderFactory.createTitledBorder("Gestion de Clientes"));

        lblCedula.setText("CEDULA");

        lblDireccion.setText("DIRECCION");

        lblNombre.setText("NOMBRE");

        lblFechaRegistro.setText("FECHA DE REGISTRO");

        lblTelefono.setText("TELEFONO");

        lblCorreo.setText("CORREO");

        txtCedula.addActionListener(this::txtCedulaActionPerformed);

        chkEstado.setText("Cliente activo");
        chkEstado.addActionListener(this::chkEstadoActionPerformed);

        lblEstado.setText("Estado");

        javax.swing.GroupLayout pnlInfoClientesLayout = new javax.swing.GroupLayout(pnlInfoClientes);
        pnlInfoClientes.setLayout(pnlInfoClientesLayout);
        pnlInfoClientesLayout.setHorizontalGroup(
            pnlInfoClientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInfoClientesLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlInfoClientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlInfoClientesLayout.createSequentialGroup()
                        .addGroup(pnlInfoClientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblFechaRegistro, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(36, 36, 36)
                        .addGroup(pnlInfoClientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlInfoClientesLayout.createSequentialGroup()
                                .addComponent(chkEstado)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addComponent(txtFechaRegistro)))
                    .addComponent(lblDireccion, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlInfoClientesLayout.createSequentialGroup()
                        .addGroup(pnlInfoClientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(78, 78, 78)
                        .addGroup(pnlInfoClientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtCorreo)
                            .addComponent(txtDireccion, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(pnlInfoClientesLayout.createSequentialGroup()
                                .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 378, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlInfoClientesLayout.createSequentialGroup()
                        .addGroup(pnlInfoClientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCedula, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(78, 78, 78)
                        .addGroup(pnlInfoClientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(pnlInfoClientesLayout.createSequentialGroup()
                                .addComponent(txtCedula)
                                .addGap(0, 0, 0))
                            .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 378, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(206, 206, 206))
        );
        pnlInfoClientesLayout.setVerticalGroup(
            pnlInfoClientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInfoClientesLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlInfoClientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCedula)
                    .addComponent(txtCedula, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlInfoClientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNombre)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlInfoClientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTelefono)
                    .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlInfoClientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCorreo)
                    .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlInfoClientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblDireccion)
                    .addComponent(txtDireccion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlInfoClientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblFechaRegistro)
                    .addComponent(txtFechaRegistro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlInfoClientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(chkEstado)
                    .addComponent(lblEstado))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        btnGuardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/guardar.png"))); // NOI18N
        btnGuardar.setText("GUARDAR");
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);

        btnLimpiar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/limpiar.png"))); // NOI18N
        btnLimpiar.setText("LIMPIAR");
        btnLimpiar.addActionListener(this::btnLimpiarActionPerformed);

        btnEditar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/actualizar.png"))); // NOI18N
        btnEditar.setText("EDITAR");
        btnEditar.addActionListener(this::btnEditarActionPerformed);

        btnBuscar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/consultas.png"))); // NOI18N
        btnBuscar.setText("BUSCAR");
        btnBuscar.addActionListener(this::btnBuscarActionPerformed);

        btnVolver.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/cerrar.png"))); // NOI18N
        btnVolver.setText("VOLVER");
        btnVolver.addActionListener(this::btnVolverActionPerformed);

        btnEliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/eliminar.png"))); // NOI18N
        btnEliminar.setText("ELIMINAR");
        btnEliminar.addActionListener(this::btnEliminarActionPerformed);

        javax.swing.GroupLayout pnlBotonesLayout = new javax.swing.GroupLayout(pnlBotones);
        pnlBotones.setLayout(pnlBotonesLayout);
        pnlBotonesLayout.setHorizontalGroup(
            pnlBotonesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlBotonesLayout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addComponent(btnGuardar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnLimpiar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnEditar)
                .addGap(18, 18, 18)
                .addComponent(btnBuscar)
                .addGap(18, 18, 18)
                .addComponent(btnVolver)
                .addGap(18, 18, 18)
                .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        pnlBotonesLayout.setVerticalGroup(
            pnlBotonesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBotonesLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(pnlBotonesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardar)
                    .addComponent(btnLimpiar)
                    .addComponent(btnBuscar)
                    .addComponent(btnVolver)
                    .addComponent(btnEliminar)
                    .addComponent(btnEditar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        lblTitulo.setText("TALLER AUTOMOTRIZ GRUPO FOURTH");

        tablaClientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "CEDULA", "NOMBRE", "TELEFONO", "CORREO", "DIRECCION", "FECHA DE REGISTRO", "ESTADO"
            }
        ));
        tablaClientes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaClientesMouseClicked(evt);
            }
        });
        tblGestionClientes.setViewportView(tablaClientes);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("GESTION DE CLIENTES");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(224, 224, 224)
                        .addComponent(lblLogo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(54, 54, 54)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTitulo)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(106, 106, 106)
                        .addComponent(tblGestionClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 692, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(72, 72, 72)
                        .addComponent(pnlBotones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(113, 113, 113)
                        .addComponent(pnlInfoClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 710, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(167, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblTitulo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel1))
                    .addComponent(lblLogo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(pnlInfoClientes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnlBotones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(tblGestionClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 246, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(280, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
    if (!validarCampos()) {
        return;
    }
    Cliente cliente = obtenerDesdeControles();
    if (clienteDAO.existe(cliente.getCedula())) {
        JOptionPane.showMessageDialog(this,
                "Ya existe un cliente con esa cédula");
        return;
    }
    if (clienteDAO.insertar(cliente)) {
        cargarTabla();
        limpiarFormulario();
        JOptionPane.showMessageDialog(this,
                "Cliente guardado correctamente");
    } else {
        JOptionPane.showMessageDialog(this,
                "No se pudo guardar; revise la consola/BD.");
    }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void chkEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkEstadoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_chkEstadoActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
    limpiarFormulario();


    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
MenuPrincipal menu = new MenuPrincipal(rol);
menu.setVisible(true);
    this.dispose();

    }//GEN-LAST:event_btnVolverActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
    if (cedulaOriginal == null) {
        JOptionPane.showMessageDialog(this,
                "Seleccione un cliente para editar");
        return;
    }
    if (!validarCampos()) {
        return;
    }
    Cliente cliente = obtenerDesdeControles();
    if (!cliente.getCedula().equals(cedulaOriginal)
            && clienteDAO.existe(cliente.getCedula())) {
        JOptionPane.showMessageDialog(this,
                "Ya existe un cliente con esa cédula");
        return;
    }
    if (clienteDAO.actualizar(cedulaOriginal, cliente)) {
        cargarTabla();
        limpiarFormulario();
        JOptionPane.showMessageDialog(this,
                "Cliente editado correctamente");
    } else {
        JOptionPane.showMessageDialog(this,
                "No se pudo actualizar.");
    }
    }//GEN-LAST:event_btnEditarActionPerformed

    private void tablaClientesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaClientesMouseClicked
    int vista = tablaClientes.getSelectedRow();
    if (vista < 0) {
        return;
    }
    filaSeleccionada = tablaClientes.convertRowIndexToModel(vista);
    Cliente c = clientesActuales.get(filaSeleccionada);
    txtCedula.setText(c.getCedula());
    txtNombre.setText(c.getNombre());
    txtTelefono.setText(c.getTelefono());
    txtCorreo.setText(c.getCorreo());
    txtDireccion.setText(c.getDireccion());
    txtFechaRegistro.setText(c.getFechaRegistro());
    chkEstado.setSelected(c.isEstado());
    cedulaOriginal = c.getCedula();
    }//GEN-LAST:event_tablaClientesMouseClicked

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
    String cedula = txtCedula.getText().trim();
    if (cedula.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Ingrese la cédula");
        return;
    }
    for (int i = 0; i < clientesActuales.size(); i++) {
        Cliente c = clientesActuales.get(i);
        if (c.getCedula().equals(cedula)) {
            tablaClientes.setRowSelectionInterval(i, i);
            filaSeleccionada = i;
            txtCedula.setText(c.getCedula());
            txtNombre.setText(c.getNombre());
            txtTelefono.setText(c.getTelefono());
            txtCorreo.setText(c.getCorreo());
            txtDireccion.setText(c.getDireccion());
            txtFechaRegistro.setText(c.getFechaRegistro());
            chkEstado.setSelected(c.isEstado());
            cedulaOriginal = c.getCedula();
            return;
        }
    }
    JOptionPane.showMessageDialog(this,
            "Cliente no encontrado");
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
    if (cedulaOriginal == null) {
        JOptionPane.showMessageDialog(this,
                "Seleccione un cliente para eliminar");
        return;
    }
    int respuesta = JOptionPane.showConfirmDialog(this,
            "¿Desea eliminar el cliente?",
            "Confirmar eliminación",
            JOptionPane.YES_NO_OPTION);
    if (respuesta != JOptionPane.YES_OPTION) {
        return;
    }
    if (clienteDAO.eliminar(cedulaOriginal)) {
        cargarTabla();
        limpiarFormulario();
        JOptionPane.showMessageDialog(this,
                "Cliente eliminado correctamente");
    } else {
        JOptionPane.showMessageDialog(this,
                "No se pudo eliminar el cliente.");
    }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void txtCedulaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCedulaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCedulaActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new GestionClientes().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JCheckBox chkEstado;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lblCedula;
    private javax.swing.JLabel lblCorreo;
    private javax.swing.JLabel lblDireccion;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblFechaRegistro;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblTelefono;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlBotones;
    private javax.swing.JPanel pnlInfoClientes;
    private javax.swing.JTable tablaClientes;
    private javax.swing.JScrollPane tblGestionClientes;
    private javax.swing.JTextField txtCedula;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JTextField txtFechaRegistro;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
