import java.util.Scanner;

public class Calificaciones_con_arreglo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("========Calificaciones========");
        //Llamamos a los metodos
        int[] calificaciones = capturarCalificaciones();
        mostrarCalificaciones(calificaciones);
        int aprobados = contarAprobados(calificaciones);
        int reprobados = contarReprobados(calificaciones);
        //Resultados finales
        System.out.println();
        System.out.println("========Resultados finales========");
        System.out.println("Alumnos aprobados: " + aprobados);
        System.out.println("Alumnos reprobados: " + reprobados);
    }
    //Capturamos las calificaciones de 10 Alumnos
    public static int[] capturarCalificaciones() {
        Scanner scanner = new Scanner(System.in);
        int totalAlumnos = 10;
        int[] calificaciones = new int[totalAlumnos];

        for (int i = 0; i < totalAlumnos; i++) {
            System.out.print("Captura la calificacion del alumno " + (i + 1) + ": ");
            int calificacion = scanner.nextInt();
    //La calificacion no puede ser mayor a 100
            while (calificacion < 0 || calificacion > 100) {
                System.out.println("Calificacion invalida, debe ser de 0 a 100");
                System.out.print("Captura la calificacion del alumno " + (i + 1) + ": ");
                calificacion = scanner.nextInt();
            }
            calificaciones[i] = calificacion;
        }
        return calificaciones;
    }
    //Mostramos las calificaciones registradas
    public static void mostrarCalificaciones(int[] calificaciones) {
        System.out.println();
        System.out.println("Calificaciones capturadas:");
        for (int i = 0; i < 10; i++) {
            System.out.println("Alumno " + (i + 1) + ": " + calificaciones[i]);
        }
    }
    //Hacemos el conteo de alumnos Aprobados y Reprobrados
    public static int contarAprobados(int[] calificaciones) {
        int aprobados = 0;
        for (int i = 0; i < 10; i++) {
            if (calificaciones[i] >= 70) {
                aprobados++;
            }
        }
        return aprobados;
    }
    public static int contarReprobados(int[] calificaciones) {
        int reprobados = 0;
        for (int i = 0; i < 10; i++) {
            if (calificaciones[i] < 70) {
                reprobados++;
            }
        }
        return reprobados;
    }
}
