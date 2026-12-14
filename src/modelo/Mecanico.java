package modelo;

public class Mecanico extends Persona {

    private String especialidad;
    private boolean estado;

    public Mecanico() {
        super("", "", "", "");
    }

    public Mecanico(String cedula, String nombre, String especialidad,
            String telefono, String correo, boolean estado) {

        super(cedula, nombre, telefono, correo);
        this.especialidad = especialidad;
        this.estado = estado;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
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
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Estado: " + (estado ? "Activo" : "Inactivo"));
    }
}
