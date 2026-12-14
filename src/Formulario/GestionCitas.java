/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Formulario;
import dao.CitaDAO;
import dao.ClienteDAO;
import dao.VehiculoDAO;
import modelo.Citas;
import modelo.Cliente;
import modelo.Vehiculo;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author crist
 */
public class GestionCitas extends javax.swing.JFrame {
    private String rol;
private ArrayList<Citas> listaCitas = new ArrayList<>();
private int filaSeleccionada = -1;
private int contadorCodigo = 1;
private final CitaDAO citaDAO = new CitaDAO();
private final ClienteDAO clienteDAO = new ClienteDAO();
private final VehiculoDAO vehiculoDAO = new VehiculoDAO();

// La BD guarda el estado como texto (Programada, Confirmada, Pendiente...).
// En la pantalla el check "Activo" significa que la cita no está cancelada.
private boolean estaActiva(Citas cita) {
    return !"Cancelada".equals(cita.getEstado())
            && !"Inactiva".equals(cita.getEstado());
}

private boolean validarClienteYVehiculo() {
    if (!clienteDAO.existe(txtIdentificacion.getText().trim())) {
        JOptionPane.showMessageDialog(this,
                "No existe un cliente con esa identificación");
        txtIdentificacion.requestFocus();
        return false;
    }

    if (!vehiculoDAO.existe(txtPlaca.getText().trim())) {
        JOptionPane.showMessageDialog(this,
                "No existe un vehículo con esa placa");
        txtPlaca.requestFocus();
        return false;
    }

    return true;
}

private void configurarTabla() {

    DefaultTableModel modelo = new DefaultTableModel(
        new Object[]{"Código", "Identificación", "Placa",
    "Fecha", "Hora", "Motivo", "Estado"}, 0) {

        @Override
        public boolean isCellEditable(int fila, int columna) {
            return false;
        }
    };

    tblCitas.setModel(modelo);

    tblCitas.setSelectionMode(
            javax.swing.ListSelectionModel.SINGLE_SELECTION);

    tblCitas.setAutoCreateRowSorter(false);
}
private void cargarTabla() {

    DefaultTableModel modelo =
            (DefaultTableModel) tblCitas.getModel();

    modelo.setRowCount(0);

    listaCitas = citaDAO.listar();

    for (Citas cita : listaCitas) {

        modelo.addRow(new Object[]{
            cita.getCodigo(),
            cita.getCliente().getCedula(),
            cita.getVehiculo() != null ? cita.getVehiculo().getPlaca() : "",
            cita.getFecha(),
            cita.getHora(),
            cita.getMotivo(),
            cita.getEstado()
        });
    }
}
private void limpiarFormulario() {

    txtIdentificacion.setText("");
    txtPlaca.setText("");
    txtFecha.setText("");
    txtHora.setText("");
    txtMotivo.setText("");

    chkActivo.setSelected(false);

    tblCitas.clearSelection();
    filaSeleccionada = -1;

    txtIdentificacion.requestFocus();
}

private boolean validarCampos() {

    if (!txtIdentificacion.getText().trim().matches("[0-9]+")) {
        JOptionPane.showMessageDialog(this,
                "La identificación debe contener solo números.");
        txtIdentificacion.requestFocus();
        return false;
    }

    if (!txtPlaca.getText().trim().matches("[A-Za-z0-9]+")) {
        JOptionPane.showMessageDialog(this,
                "La placa debe contener solo letras y números.");
        txtPlaca.requestFocus();
        return false;
    }

    try {
        java.time.LocalDate.parse(txtFecha.getText().trim());

    } catch (java.time.format.DateTimeParseException e) {
        JOptionPane.showMessageDialog(this,
                "Ingrese una fecha válida en formato yyyy-MM-dd.");
        txtFecha.requestFocus();
        return false;
    }

    if (!txtHora.getText().trim().matches(
            "([01][0-9]|2[0-3]):[0-5][0-9](:[0-5][0-9])?")) {

        JOptionPane.showMessageDialog(this,
                "Ingrese una hora válida en formato HH:mm.");
        txtHora.requestFocus();
        return false;
    }

    if (!txtMotivo.getText().trim().matches(
            "[\\p{L}0-9 ,.;:()/-]+")) {

        JOptionPane.showMessageDialog(this,
                "Ingrese un motivo válido.");
        txtMotivo.requestFocus();
        return false;
    }

    return true;
}

private Citas obtenerDesdeControles() {

    Cliente cliente = new Cliente(
            txtIdentificacion.getText().trim(),
            "", "", "", "", "", true);

    Vehiculo vehiculo = new Vehiculo();
    vehiculo.setPlaca(txtPlaca.getText().trim());

    Citas cita = new Citas(
            contadorCodigo,
            txtFecha.getText().trim(),
            txtHora.getText().trim(),
            txtMotivo.getText().trim(),
            chkActivo.isSelected() ? "Programada" : "Cancelada",
            cliente,
            vehiculo,
            null
    );

    return cita;
}
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(GestionCitas.class.getName());

    /**
     * Creates new form GestionCitas
     */
    public GestionCitas() {
      initComponents();
    setLocationRelativeTo(null);
    configurarTabla();
    cargarTabla();
    limpiarFormulario();
    }
    
    public GestionCitas(String rol) {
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

        lblGestionCitas = new javax.swing.JLabel();
        lblLogo = new javax.swing.JLabel();
        lblTitulo = new javax.swing.JLabel();
        pnlInfoCitas = new javax.swing.JPanel();
        lblMotivo = new javax.swing.JLabel();
        lblHora = new javax.swing.JLabel();
        lblFecha = new javax.swing.JLabel();
        lblEstado = new javax.swing.JLabel();
        lblIdentificacion = new javax.swing.JLabel();
        lblPlaca = new javax.swing.JLabel();
        txtHora = new javax.swing.JTextField();
        txtMotivo = new javax.swing.JTextField();
        txtIdentificacion = new javax.swing.JTextField();
        txtPlaca = new javax.swing.JTextField();
        txtFecha = new javax.swing.JTextField();
        chkActivo = new javax.swing.JCheckBox();
        pnlBotones = new javax.swing.JPanel();
        btnGuardar = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblCitas = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lblGestionCitas.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblGestionCitas.setText("GESTION DE CITAS");

        lblLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/logo_fourth_100x70.png"))); // NOI18N

        lblTitulo.setText("TALLER AUTOMOTRIZ GRUPO FOURTH");

        pnlInfoCitas.setBorder(javax.swing.BorderFactory.createTitledBorder("Gestion de Citas"));

        lblMotivo.setText("Motivo");

        lblHora.setText("Hora");

        lblFecha.setText("Fecha");

        lblEstado.setText("Cita Activa");

        lblIdentificacion.setText("Identificacion");

        lblPlaca.setText("Placa");

        chkActivo.addActionListener(this::chkActivoActionPerformed);

        javax.swing.GroupLayout pnlInfoCitasLayout = new javax.swing.GroupLayout(pnlInfoCitas);
        pnlInfoCitas.setLayout(pnlInfoCitasLayout);
        pnlInfoCitasLayout.setHorizontalGroup(
            pnlInfoCitasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInfoCitasLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(pnlInfoCitasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblHora, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblMotivo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblEstado, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblIdentificacion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblPlaca, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblFecha, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(pnlInfoCitasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtHora, javax.swing.GroupLayout.PREFERRED_SIZE, 496, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtIdentificacion, javax.swing.GroupLayout.PREFERRED_SIZE, 496, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPlaca, javax.swing.GroupLayout.PREFERRED_SIZE, 496, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 496, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtMotivo, javax.swing.GroupLayout.PREFERRED_SIZE, 496, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(chkActivo))
                .addContainerGap(157, Short.MAX_VALUE))
        );
        pnlInfoCitasLayout.setVerticalGroup(
            pnlInfoCitasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInfoCitasLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlInfoCitasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblIdentificacion)
                    .addComponent(txtIdentificacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(31, 31, 31)
                .addGroup(pnlInfoCitasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtPlaca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblPlaca))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 45, Short.MAX_VALUE)
                .addGroup(pnlInfoCitasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblFecha))
                .addGap(29, 29, 29)
                .addGroup(pnlInfoCitasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblHora)
                    .addComponent(txtHora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(21, 21, 21)
                .addGroup(pnlInfoCitasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMotivo)
                    .addComponent(txtMotivo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(23, 23, 23)
                .addGroup(pnlInfoCitasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblEstado)
                    .addComponent(chkActivo))
                .addGap(14, 14, 14))
        );

        btnGuardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/guardar.png"))); // NOI18N
        btnGuardar.setText("GUARDAR");
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);

        btnBuscar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/consultas.png"))); // NOI18N
        btnBuscar.setText("BUSCAR");
        btnBuscar.addActionListener(this::btnBuscarActionPerformed);

        btnEliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/eliminar.png"))); // NOI18N
        btnEliminar.setText("ELIMINAR");
        btnEliminar.addActionListener(this::btnEliminarActionPerformed);

        btnEditar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/actualizar.png"))); // NOI18N
        btnEditar.setText("EDITAR");
        btnEditar.addActionListener(this::btnEditarActionPerformed);

        btnLimpiar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/limpiar.png"))); // NOI18N
        btnLimpiar.setText("LIMPIAR");
        btnLimpiar.addActionListener(this::btnLimpiarActionPerformed);

        btnVolver.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/cerrar.png"))); // NOI18N
        btnVolver.setText("VOLVER");
        btnVolver.addActionListener(this::btnVolverActionPerformed);

        javax.swing.GroupLayout pnlBotonesLayout = new javax.swing.GroupLayout(pnlBotones);
        pnlBotones.setLayout(pnlBotonesLayout);
        pnlBotonesLayout.setHorizontalGroup(
            pnlBotonesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBotonesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnGuardar)
                .addGap(12, 12, 12)
                .addComponent(btnEditar)
                .addGap(18, 18, 18)
                .addComponent(btnEliminar)
                .addGap(26, 26, 26)
                .addComponent(btnBuscar)
                .addGap(18, 18, 18)
                .addComponent(btnLimpiar)
                .addGap(28, 28, 28)
                .addComponent(btnVolver)
                .addContainerGap(28, Short.MAX_VALUE))
        );
        pnlBotonesLayout.setVerticalGroup(
            pnlBotonesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBotonesLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(pnlBotonesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardar)
                    .addComponent(btnEliminar)
                    .addComponent(btnEditar)
                    .addComponent(btnBuscar)
                    .addComponent(btnLimpiar)
                    .addComponent(btnVolver))
                .addContainerGap(26, Short.MAX_VALUE))
        );

        tblCitas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Codigo", "Cliente", "Vehiculo", "Fecha", "Hora", "Motivo", "Estado"
            }
        ));
        tblCitas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblCitasMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblCitas);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(46, 46, 46)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 788, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pnlBotones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(211, 211, 211)
                        .addComponent(lblLogo)
                        .addGap(66, 66, 66)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblGestionCitas, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblTitulo)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addComponent(pnlInfoCitas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(186, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addComponent(lblTitulo)
                        .addGap(18, 18, 18)
                        .addComponent(lblGestionCitas)))
                .addGap(35, 35, 35)
                .addComponent(pnlInfoCitas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlBotones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        if (!validarCampos()) {
            return;
        }

        if (!validarClienteYVehiculo()) {
            return;
        }

        contadorCodigo = citaDAO.siguienteCodigo();

        if (contadorCodigo < 0) {
            JOptionPane.showMessageDialog(this,
                    "No se pudo conectar con la base de datos");
            return;
        }

        Citas cita = obtenerDesdeControles();

        if (citaDAO.insertar(cita)) {
            cargarTabla();
            limpiarFormulario();
            JOptionPane.showMessageDialog(this,
                    "Cita guardada correctamente");
        } else {
            JOptionPane.showMessageDialog(this,
                    "No se pudo guardar la cita en la base de datos");
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione una cita para editar");
            return;
        }

        if (!validarCampos()) {
            return;
        }

        if (!validarClienteYVehiculo()) {
            return;
        }

        Citas original = listaCitas.get(filaSeleccionada);
        Citas cita = obtenerDesdeControles();
        cita.setCodigo(original.getCodigo());
        cita.setUsuarioRegistro(original.getUsuarioRegistro());

        // Si sigue activa se conserva el estado que tenía (Confirmada, Pendiente...)
        if (chkActivo.isSelected() && estaActiva(original)) {
            cita.setEstado(original.getEstado());
        }

        if (citaDAO.actualizar(original.getCodigo(), cita)) {
            cargarTabla();
            limpiarFormulario();
            JOptionPane.showMessageDialog(this,
                    "Cita editada correctamente");
        } else {
            JOptionPane.showMessageDialog(this,
                    "No se pudo editar la cita en la base de datos");
        }
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        String identificacion = txtIdentificacion.getText().trim();

        if (identificacion.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Ingrese la identificación");
            return;
        }

        for (int i = 0; i < listaCitas.size(); i++) {

            Citas cita = listaCitas.get(i);

            if (cita.getCliente().getCedula().equals(identificacion)) {

                tblCitas.setRowSelectionInterval(i, i);
                filaSeleccionada = i;

                txtPlaca.setText(cita.getVehiculo().getPlaca());
                txtFecha.setText(cita.getFecha());
                txtHora.setText(cita.getHora());
                txtMotivo.setText(cita.getMotivo());
                chkActivo.setSelected(estaActiva(cita));

                return;
            }
        }

        JOptionPane.showMessageDialog(this,
                "No se encontró ninguna cita");
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void chkActivoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkActivoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_chkActivoActionPerformed

    private void tblCitasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblCitasMouseClicked
        filaSeleccionada = tblCitas.getSelectedRow();

        if (filaSeleccionada != -1) {

            Citas cita = listaCitas.get(filaSeleccionada);

            txtIdentificacion.setText(cita.getCliente().getCedula());
            txtPlaca.setText(cita.getVehiculo().getPlaca());
            txtFecha.setText(cita.getFecha());
            txtHora.setText(cita.getHora());
            txtMotivo.setText(cita.getMotivo());
            chkActivo.setSelected(estaActiva(cita));
        }
    }//GEN-LAST:event_tblCitasMouseClicked

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione una cita para eliminar");
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Desea eliminar la cita?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION);

        if (respuesta == JOptionPane.YES_OPTION) {

            int codigo = listaCitas.get(filaSeleccionada).getCodigo();

            if (citaDAO.eliminar(codigo)) {
                cargarTabla();
                limpiarFormulario();
                JOptionPane.showMessageDialog(this,
                        "Cita eliminada correctamente");
            } else {
                JOptionPane.showMessageDialog(this,
                        "No se pudo eliminar la cita de la base de datos");
            }
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed

dispose();

    }//GEN-LAST:event_btnVolverActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
limpiarFormulario();
    }//GEN-LAST:event_btnLimpiarActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new GestionCitas().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JCheckBox chkActivo;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblFecha;
    private javax.swing.JLabel lblGestionCitas;
    private javax.swing.JLabel lblHora;
    private javax.swing.JLabel lblIdentificacion;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblMotivo;
    private javax.swing.JLabel lblPlaca;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlBotones;
    private javax.swing.JPanel pnlInfoCitas;
    private javax.swing.JTable tblCitas;
    private javax.swing.JTextField txtFecha;
    private javax.swing.JTextField txtHora;
    private javax.swing.JTextField txtIdentificacion;
    private javax.swing.JTextField txtMotivo;
    private javax.swing.JTextField txtPlaca;
    // End of variables declaration//GEN-END:variables
}
