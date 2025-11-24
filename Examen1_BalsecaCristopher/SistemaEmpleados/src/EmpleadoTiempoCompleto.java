public class EmpleadoTiempoCompleto extends Empleado {
    private double salarioBase;
    private double bono;

    public EmpleadoTiempoCompleto(String codigo, String nombre, String apellido, String cargo, double salarioBase, double bono) {
        super(codigo, nombre, apellido, cargo);
        if (salarioBase<0){
            throw new IllegalArgumentException("Salario base no puede ser menor a 0");
        }
        if (bono<0){
            throw new IllegalArgumentException("Bono no puede ser menor a 0");
        }
        this.salarioBase = salarioBase;
        this.bono = bono;
    }

    @Override
    public double sueldoTotal() {
        return salarioBase+bono;
    }

    @Override
    public String toString() {
        return super.toString()+"\nSalario Base: "+salarioBase+
                "\nBono: $"+bono;
    }
}