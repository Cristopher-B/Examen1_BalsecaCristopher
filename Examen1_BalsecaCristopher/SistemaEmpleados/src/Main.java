import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        System.out.println("===MENÚ DE EMPLEADOS===");
        System.out.println("1. Registrar empleado de tiempo completo.\n2. Registrar empleado de medio tiempo.\n3. Mostrar empleados registrados.\n4. Mostrar estadísticas.\n5. Salir.");
        System.out.println("Ingrese una opción (1-5): ");
        int opcion= scanner.nextInt();

        if (opcion==1){
            Empleado e1 = new EmpleadoTiempoCompleto("001","Maria","Perez","Jefe",2500.0,20.5);

        }
    }
}