import java.util.Scanner;
public class Alreves {
        public static void main(String[] args) {
            System.out.println("===================================");
            int[] numeros = {5, 12, 7, 20, 33, 8, 15, 27, 40, 3};
            //MOSTRAR ARREGLO ORIGINAL
            mostrarArreglo(numeros);
            System.out.println("===================================");
            //INVERTIR EL ARREGLO
            invertirArreglo(numeros);
            mostrarArreglo(numeros);
            System.out.println("===================================");
            //BUSCAR UN NUMERO
            buscarNumero(numeros, 20);
            buscarNumero(numeros, 99);
        }
        //DESARROLLO DE METODOS
        public static void mostrarArreglo(int[] arreglo) {
            for (int i = 0; i < arreglo.length; i++) {
                System.out.print(arreglo[i]);
                if (i < arreglo.length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println();
        }
        public static void invertirArreglo(int[] arreglo) {
            int inicio = 0;
            int fin = arreglo.length - 1;
            while (inicio < fin) {
                int temp = arreglo[inicio];
                arreglo[inicio] = arreglo[fin];
                arreglo[fin] = temp;
                inicio++;
                fin--;
            }
        }
        public static int buscarNumero(int[] arreglo, int buscado) {
            for (int i = 0; i < arreglo.length; i++) {
                if (arreglo[i] == buscado) {
                    System.out.println("El " + buscado + " quedó en la posición " + (i + 1));
                    return i + 1;
                }
            }
            System.out.println("El " + buscado + " no está en el arreglo (-1)");
            return -1;
        }
    }

