public class EmpleadoMedioTiempo extends Empleado{
    private double pagoHora;
    private double horasTrabajadas;

    public EmpleadoMedioTiempo(String codigo, String nombre, String apellido, String cargo, double pagoHora, double horasTrabajadas) {
        super(codigo, nombre, apellido, cargo);
        if (pagoHora<=0) {
            throw new IllegalArgumentException("El pago no puede ser menor o igual a 0");
        }
        if (horasTrabajadas<0) {
            throw new IllegalArgumentException("Las horas trabajadas no deben ser menores a 0");
        }
        this.pagoHora = pagoHora;
        this.horasTrabajadas = horasTrabajadas;
    }

    public double getPagoHora() {
        return pagoHora;
    }

    public double getHorasTrabajadas(){
        return horasTrabajadas;
    }

    @Override
    public double sueldoTotal() {
        return pagoHora * horasTrabajadas;
    }

    @Override
    public String toString() {
        return super.toString()+"\nHoras trabajadas: "+horasTrabajadas+
                "\nPago por hora: $"+pagoHora;
    }
}