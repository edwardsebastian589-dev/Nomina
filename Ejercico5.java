
import java.util.Scanner;

public class Ejercico5 {


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        final int EMPLEADOS = 10;

        // Vectores
        String[] nombre = new String[EMPLEADOS];
        String[] apellido = new String[EMPLEADOS];
        String[] departamento = new String[EMPLEADOS];
        int[] anioIngreso = new int[EMPLEADOS];
        String[] codigo = new String[EMPLEADOS];

        double[][] datos = new double[EMPLEADOS][9];
       
        int opcion;

        do {
            System.out.println("\n=========  NOMINA =========");
            System.out.println("1. Crear Nomina");
            System.out.println("2. Modificar Registro");
            System.out.println("3. Salir");
            System.out.print("Seleccione opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    for (int i = 0; i < EMPLEADOS; i++) {

                        System.out.println("\nEmpleado #" + (i + 1));

                        System.out.print("Nombre: ");
                        nombre[i] = sc.nextLine();

                        System.out.print("Apellido: ");
                        apellido[i] = sc.nextLine();

                        System.out.print("Departamento/Puesto: ");
                        departamento[i] = sc.nextLine();

                        System.out.print("Año de ingreso: ");
                        anioIngreso[i] = sc.nextInt();

                        System.out.print("Salario RD$: ");
                        datos[i][0] = sc.nextDouble();

                        System.out.print("Descuento Prestamo (0 si no tiene): ");
                        datos[i][1] = sc.nextDouble();

                        sc.nextLine();

                        codigo[i] = (i + 1) + "" +
                                nombre[i].toUpperCase().charAt(0) +
                                apellido[i].toUpperCase().charAt(0) +
                                anioIngreso[i];

                        datos[i][2] = datos[i][0] * 0.0304; 
                        datos[i][3] = datos[i][0] * 0.0710; 
                        datos[i][4] = datos[i][0] * 0.0287; 
                        datos[i][5] = datos[i][0] * 0.0710; 

                        double baseISR = datos[i][0] - (datos[i][2] + datos[i][4]);
                        datos[i][6] = baseISR * 0.10; 

                        datos[i][7] = datos[i][1] + datos[i][2] + datos[i][4] + datos[i][6];

                        datos[i][8] = datos[i][0] - datos[i][7];
                    }

                    System.out.println("\n==============================================================");
                    System.out.println("        EMPRESA EDW - NOMINA (Valores en RD$)");
                    System.out.println("==============================================================");

                    System.out.println("COD\tDEPTO\tNOMBRE\tAPELLIDO\tSALARIO\tPREST\tSFS\tSFSE\tAFP\tAFPE\tISR\tT.DES\tS.TOTAL");

                    for (int i = 0; i < EMPLEADOS; i++) {
                        System.out.println(
                                codigo[i] + "\t" +
                                departamento[i] + "\t" +
                                nombre[i] + "\t" +
                                apellido[i] + "\t" +
                                datos[i][0] + "\t" +
                                datos[i][1] + "\t" +
                                datos[i][2] + "\t" +
                                datos[i][3] + "\t" +
                                datos[i][4] + "\t" +
                                datos[i][5] + "\t" +
                                datos[i][6] + "\t" +
                                datos[i][7] + "\t" +
                                datos[i][8]
                        );
                    }

                    break;

                case 2:
                    System.out.print("Ingrese numero de empleado a modificar (1-10): ");
                    int mod = sc.nextInt() - 1;

                    if (mod >= 0 && mod < EMPLEADOS) {

                        System.out.print("Nuevo salario RD$: ");
                        datos[mod][0] = sc.nextDouble();

                        System.out.print("Nuevo prestamo: ");
                        datos[mod][1] = sc.nextDouble();

                        datos[mod][2] = datos[mod][0] * 0.0304;
                        datos[mod][4] = datos[mod][0] * 0.0287;

                        double baseISR = datos[mod][0] - (datos[mod][2] + datos[mod][4]);
                        datos[mod][6] = baseISR * 0.10;

                        datos[mod][7] = datos[mod][1] + datos[mod][2] + datos[mod][4] + datos[mod][6];
                        datos[mod][8] = datos[mod][0] - datos[mod][7];

                        System.out.println("Registro actualizado correctamente.");
                    } else {
                        System.out.println("Empleado no valido.");
                    }

                    break;

                case 3:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 3);

        sc.close();
    }
}
 


