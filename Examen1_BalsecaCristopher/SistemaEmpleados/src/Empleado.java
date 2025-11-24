public abstract class Empleado {
    private String codigo;
    private String nombre;
    private String apellido;
    private String cargo;

    public Empleado(String codigo, String nombre, String apellido, String cargo) {
        if (codigo == null || codigo.isEmpty()){
            throw new IllegalArgumentException("El codigo no puede estar vacio");
        }
        if (nombre == null || nombre.isEmpty()){
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        if (apellido == null || apellido.isEmpty()){
            throw new IllegalArgumentException("El apellido no puede estar vacio");
        }
        if (cargo == null || cargo.isEmpty()){
            throw new IllegalArgumentException("El cargo no puede estar vacio");
        }
        this.codigo = codigo;
        this.nombre = nombre;
        this.apellido = apellido;
        this.cargo = cargo;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public abstract double sueldoTotal();

    @Override
    public String toString() {
        return "Codigo: " + codigo +"\nNombre: " + nombre  +
                "\nApellido: " + apellido +
                "\nCargo: " + cargo;
    }
}
