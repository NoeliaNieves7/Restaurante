package usuario;
public class Usuario {
    private String nombre;
    private String cedula;
    private String rol;
    public Usuario(String nombre, String cedula, String rol) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.rol = rol;
    }
    public boolean registrar() {
        if(nombre.isEmpty() || cedula.isEmpty() || rol.isEmpty()){
            return false;
        }
        return true;
    }
}
