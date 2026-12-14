/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Formulario;
import dao.ServicioDAO;
import modelo.Servicio;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author crist
 */

public class GestionServicios extends javax.swing.JFrame {

    private String rol;
    private final ServicioDAO servicioDAO = new ServicioDAO();
    private ArrayList<Servicio> listaServicios = new ArrayList<>();
    private int filaSeleccionada = -1;

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(GestionServicios.class.getName());

public GestionServicios() {
    initComponents();
    setLocationRelativeTo(null);
    configurarTabla();
    cargarTabla();
    limpiarFormulario();
}
    
public GestionServicios(String rol) {
    initComponents();
    this.rol = rol;
    setLocationRelativeTo(null);
    configurarTabla();
    cargarTabla();
    limpiarFormulario();
}

private void configurarTabla() {

    DefaultTableModel modelo = new DefaultTableModel(
                    new Object[]{"Código", "Nombre", "Descripción",
                        "Precio", "Duración (aprox)", "Estado"}, 0) {

        @Override
        public boolean isCellEditable(int fila, int columna) {
            return false;
        }
    };

    tblInfoServicios.setModel(modelo);

  tblInfoServicios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

    tblInfoServicios.setAutoCreateRowSorter(false);
}

private void cargarTabla() {

    javax.swing.table.DefaultTableModel modelo =
            (javax.swing.table.DefaultTableModel) tblInfoServicios.getModel();

    modelo.setRowCount(0);

    listaServicios = servicioDAO.listar();

    for (Servicio servicio : listaServicios) {

        modelo.addRow(new Object[]{
            servicio.getCodigo(),
            servicio.getNombre(),
            servicio.getDescripcion(),
            servicio.getPrecio(),
servicio.getDuracionEstimada() + " minutos",
servicio.isEstado() ? "Activo" : "Inactivo"
        });
    }
}

private void limpiarFormulario() {

    txtCodigo.setText("");
    txtNombre.setText("");
    txtDescripcion.setText("");
    txtPrecio.setText("");
    txtDuracion.setText("");

    chkActivo.setSelected(false);

    tblInfoServicios.clearSelection();
    filaSeleccionada = -1;

    txtCodigo.requestFocus();
}

private Servicio obtenerDesdeControles() {
    return new Servicio(
            Integer.parseInt(txtCodigo.getText().trim()),
            txtDescripcion.getText().trim(),
            Double.parseDouble(txtPrecio.getText().trim()),
            "",
            false,
            null,
            null,
            txtNombre.getText().trim(),
            Integer.parseInt(txtDuracion.getText().trim()),
            chkActivo.isSelected()
    );
}
private boolean validarCampos() {

    if (txtCodigo.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Ingrese el código del servicio.");
        txtCodigo.requestFocus();
        return false;
    }

    if (txtNombre.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Ingrese el nombre del servicio.");
        txtNombre.requestFocus();
        return false;
    }

    if (txtDescripcion.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Ingrese la descripción del servicio.");
        txtDescripcion.requestFocus();
        return false;
    }

    if (txtPrecio.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Ingrese el precio del servicio.");
        txtPrecio.requestFocus();
        return false;
    }

    if (txtDuracion.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Ingrese la duración del servicio.");
        txtDuracion.requestFocus();
        return false;
    }

    return true;
}

    private boolean validarNumeros() {

    if (!txtCodigo.getText().trim().matches("[0-9]+")) {
        JOptionPane.showMessageDialog(this,
                "El código debe contener solo números.");
        txtCodigo.requestFocus();
        return false;
    }

    if (!txtNombre.getText().trim().matches("[\\p{L} ]+")) {
        JOptionPane.showMessageDialog(this,
                "El nombre debe contener solo letras.");
        txtNombre.requestFocus();
        return false;
    }

    if (!txtDescripcion.getText().trim().matches("[\\p{L}0-9 ,.;:()/-]+")) {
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

    if (!txtDuracion.getText().trim().matches("[0-9]+")) {
        JOptionPane.showMessageDialog(this,
                "La duración debe contener solo números.");
        txtDuracion.requestFocus();
        return false;
    }

    return true;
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
        tblInfoServicios = new javax.swing.JTable();
        lblGestionServicios = new javax.swing.JLabel();
        lblLogo = new javax.swing.JLabel();
        lblTitulo = new javax.swing.JLabel();
        pnlInfoServicios = new javax.swing.JPanel();
        lblCodigo = new javax.swing.JLabel();
        txtDuracion = new javax.swing.JTextField();
        lblPrecio = new javax.swing.JLabel();
        lblDuracion = new javax.swing.JLabel();
        lblNombre = new javax.swing.JLabel();
        lblDescripcion = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        txtNombre = new javax.swing.JTextField();
        txtDescripcion = new javax.swing.JTextField();
        chkActivo = new javax.swing.JCheckBox();
        txtPrecio = new javax.swing.JTextField();
        jPanel2 = new javax.swing.JPanel();
        btnGuardar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        tblInfoServicios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Codigo", "Nombre", "Descripcion", "Precio", "Duracion (aprox)", "Estado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblInfoServicios.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblInfoServiciosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblInfoServicios);

        lblGestionServicios.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblGestionServicios.setText("GESTION DE SERVICIOS");

        lblLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/logo_fourth_100x70.png"))); // NOI18N

        lblTitulo.setText("TALLER AUTOMOTRIZ GRUPO FOURTH");

        pnlInfoServicios.setBorder(javax.swing.BorderFactory.createTitledBorder("Gestion de Servicios"));

        lblCodigo.setText("Código:");

        lblPrecio.setText("Precio:");

        lblDuracion.setText("Duracion aproximida:");

        lblNombre.setText("Nombre:");

        lblDescripcion.setText("Descripcion:");

        txtCodigo.addActionListener(this::txtCodigoActionPerformed);

        txtNombre.addActionListener(this::txtNombreActionPerformed);

        chkActivo.setText("Servicio activo");

        javax.swing.GroupLayout pnlInfoServiciosLayout = new javax.swing.GroupLayout(pnlInfoServicios);
        pnlInfoServicios.setLayout(pnlInfoServiciosLayout);
        pnlInfoServiciosLayout.setHorizontalGroup(
            pnlInfoServiciosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInfoServiciosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlInfoServiciosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlInfoServiciosLayout.createSequentialGroup()
                        .addComponent(lblDuracion)
                        .addGap(29, 29, 29))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlInfoServiciosLayout.createSequentialGroup()
                        .addComponent(lblPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlInfoServiciosLayout.createSequentialGroup()
                        .addComponent(lblDescripcion)
                        .addGap(28, 28, 28))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlInfoServiciosLayout.createSequentialGroup()
                        .addGroup(pnlInfoServiciosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)))
                .addGroup(pnlInfoServiciosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(chkActivo)
                    .addComponent(txtDuracion)
                    .addComponent(txtPrecio)
                    .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 556, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNombre)
                    .addComponent(txtDescripcion))
                .addGap(51, 51, 51))
        );
        pnlInfoServiciosLayout.setVerticalGroup(
            pnlInfoServiciosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInfoServiciosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlInfoServiciosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCodigo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlInfoServiciosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNombre))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlInfoServiciosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblDescripcion))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlInfoServiciosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPrecio)
                    .addComponent(txtPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlInfoServiciosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDuracion)
                    .addComponent(txtDuracion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(chkActivo)
                .addContainerGap(34, Short.MAX_VALUE))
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

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(btnGuardar)
                .addGap(18, 18, 18)
                .addComponent(btnLimpiar)
                .addGap(18, 18, 18)
                .addComponent(btnEditar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnVolver)
                .addGap(18, 18, 18)
                .addComponent(btnEliminar)
                .addContainerGap(57, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardar)
                    .addComponent(btnLimpiar)
                    .addComponent(btnEditar)
                    .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnVolver)
                    .addComponent(btnEliminar))
                .addContainerGap(48, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(206, 206, 206)
                        .addComponent(lblLogo)
                        .addGap(60, 60, 60)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTitulo)
                            .addComponent(lblGestionServicios, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(74, 74, 74)
                        .addComponent(pnlInfoServicios, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(77, 77, 77)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(42, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 781, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblTitulo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblGestionServicios, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lblLogo))
                .addGap(18, 18, 18)
                .addComponent(pnlInfoServicios, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 421, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtCodigoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCodigoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCodigoActionPerformed

    private void txtNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombreActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
    limpiarFormulario();


    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        dispose();


    }//GEN-LAST:event_btnVolverActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        if (!validarCampos()) {
            return;
        }

        if (!validarNumeros()) {
            return;
        }

        Servicio servicio = obtenerDesdeControles();

        if (servicioDAO.existe(servicio.getCodigo())) {
            JOptionPane.showMessageDialog(this,
                    "Ya existe un servicio con ese código");
            txtCodigo.requestFocus();
            return;
        }

        if (servicioDAO.insertar(servicio)) {
            cargarTabla();
            limpiarFormulario();
            JOptionPane.showMessageDialog(this,
                    "Servicio agregado correctamente");
        } else {
            JOptionPane.showMessageDialog(this,
                    "No se pudo guardar el servicio en la base de datos");
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un servicio de la tabla para editar");
            return;
        }

        if (!validarCampos()) {
            return;
        }

        if (!validarNumeros()) {
            return;
        }

        Servicio original = listaServicios.get(filaSeleccionada);
        Servicio actualizado = obtenerDesdeControles();

        if (actualizado.getCodigo() != original.getCodigo()
                && servicioDAO.existe(actualizado.getCodigo())) {
            JOptionPane.showMessageDialog(this,
                    "Ya existe un servicio con ese código");
            txtCodigo.requestFocus();
            return;
        }

        // La pantalla no maneja fecha, vehículo ni mecánico: se conservan los guardados
        actualizado.setFecha(original.getFecha());
        actualizado.setCompletado(original.isCompletado());
        actualizado.setVehiculo(original.getVehiculo());
        actualizado.setMecanico(original.getMecanico());

        if (servicioDAO.actualizar(original.getCodigo(), actualizado)) {
            cargarTabla();
            limpiarFormulario();
            JOptionPane.showMessageDialog(this,
                    "Servicio actualizado correctamente");
        } else {
            JOptionPane.showMessageDialog(this,
                    "No se pudo actualizar el servicio. "
                    + "Si cambió el código, puede estar usado en una orden.");
        }
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        if (filaSeleccionada < 0) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un servicio de la tabla para eliminar");
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro de que desea eliminar este servicio?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        int codigo = listaServicios.get(filaSeleccionada).getCodigo();

        if (servicioDAO.eliminar(codigo)) {
            cargarTabla();
            limpiarFormulario();
            JOptionPane.showMessageDialog(this,
                    "Servicio eliminado correctamente");
        } else {
            JOptionPane.showMessageDialog(this,
                    "No se pudo eliminar el servicio. "
                    + "Puede estar incluido en una orden de servicio.");
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
     String texto = txtCodigo.getText().trim();

if (texto.isEmpty()) {
    javax.swing.JOptionPane.showMessageDialog(this,
            "Ingrese el código del servicio que desea buscar");
    txtCodigo.requestFocus();
    return;
}

int codigo;

try {
    codigo = Integer.parseInt(texto);
} catch (NumberFormatException e) {
    javax.swing.JOptionPane.showMessageDialog(this,
            "El código debe ser un número válido");
    return;
}

for (Servicio servicio : listaServicios) {

    if (servicio.getCodigo() == codigo) {

        int fila = listaServicios.indexOf(servicio);

        tblInfoServicios.setRowSelectionInterval(fila, fila);
        filaSeleccionada = fila;

        txtNombre.setText(servicio.getNombre());
        txtDescripcion.setText(servicio.getDescripcion());
        txtPrecio.setText(String.valueOf(servicio.getPrecio()));
        txtDuracion.setText(String.valueOf(servicio.getDuracionEstimada()));
        chkActivo.setSelected(servicio.isEstado());

        return;
    }
}

javax.swing.JOptionPane.showMessageDialog(this,
        "No se encontró un servicio con ese código");
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void tblInfoServiciosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblInfoServiciosMouseClicked
filaSeleccionada = tblInfoServicios.getSelectedRow();

if (filaSeleccionada >= 0) {

    Servicio servicio = listaServicios.get(filaSeleccionada);

    txtCodigo.setText(String.valueOf(servicio.getCodigo()));
    txtNombre.setText(servicio.getNombre());
    txtDescripcion.setText(servicio.getDescripcion());
    txtPrecio.setText(String.valueOf(servicio.getPrecio()));
    txtDuracion.setText(String.valueOf(servicio.getDuracionEstimada()));
    chkActivo.setSelected(servicio.isEstado());
}
    }//GEN-LAST:event_tblInfoServiciosMouseClicked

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
        java.awt.EventQueue.invokeLater(() -> new GestionServicios().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JCheckBox chkActivo;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblDescripcion;
    private javax.swing.JLabel lblDuracion;
    private javax.swing.JLabel lblGestionServicios;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblPrecio;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlInfoServicios;
    private javax.swing.JTable tblInfoServicios;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtDescripcion;
    private javax.swing.JTextField txtDuracion;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtPrecio;
    // End of variables declaration//GEN-END:variables
}

