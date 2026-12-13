
package modelo;

public class Cliente extends Persona {

    private String direccion;
    private String fechaRegistro;
    private boolean estado;

    public Cliente(String cedula, String nombre,
                   String telefono, String correo,
                   String direccion, String fechaRegistro,
                   boolean estado) {

        super(cedula, nombre, telefono, correo);
        this.direccion = direccion;
        this.fechaRegistro = fechaRegistro;
        this.estado = estado;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("DirecciOn: " + direccion);
        System.out.println("Fecha de registro: " + fechaRegistro);
        System.out.println("Estado: " +
                (estado ? "Activo" : "Inactivo"));
    }
}
