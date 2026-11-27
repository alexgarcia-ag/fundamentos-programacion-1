import java.util.Scanner;
public class Lacurva {
    public static void main(String[] args) {
        //Mostrar arreglo original
        int[] calif = {55, 68, 72, 90, 61, 98, 45, 77, 83, 59};
        mostrarArreglo(calif);
        System.out.println("=======================");

        aplicarCurva(calif);
        mostrarArreglo(calif);
        int aprobados = contarAprobados(calif);

        //Mostrar arreglo ya modificado
        System.out.println("=======================");
        System.out.println("Aprobados después de la curva: "+aprobados);
    }
        //Conteo final
    public static void mostrarArreglo(int[] calif) {
        for (int i = 0; i < calif.length; i++) {
            System.out.println("Alumno " + (i + 1) + ": " + calif[i]);
        }
    }
        //Desarollo de metodos
    public static void aplicarCurva(int[] calif) {
        for (int i = 0; i < calif.length; i++) {
            calif[i] = calif[i] + 5;
            if (calif[i] > 100) {
                calif[i] = 100;
            }
        }
    }

    public static int contarAprobados(int[] calif) {
        int aprobados = 0;
        for (int i = 0; i < calif.length; i++) {
            if (calif[i] >= 70) {
                aprobados++;
            }
        }
        return aprobados;
    }
}
