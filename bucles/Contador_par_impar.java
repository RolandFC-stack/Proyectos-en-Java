
package Contador_par_impar;

import java.util.Scanner;

/**
 * Leer 10 números y hallar e imprimir el 
 * promedio de los pares, por un lado, y de los impares por el otro.
 */
public class Bucle_01_138 {

    public static void main(String[] args) {
        int NRO=0, SumaPar=0, CantPar=0;
        double PromedPar=0, PromedioImpar=0;
        int Cceros=0, SumaImpar=0, CantImpar=0;

        Scanner scanner = new Scanner(System.in);

        for (int c = 1; c <= 10; c++) {
            System.out.println("Ingrese su número");

            try {
                NRO = scanner.nextInt();

                if (NRO == 0) {
                    Cceros++;
                } else if (NRO % 2 == 0) {
                    SumaPar += NRO;
                    CantPar++;
                } else {
                    SumaImpar += NRO;
                    CantImpar++;
                }

            } catch (Exception e) {
                System.out.println("Error: debe ingresar un número entero.");
                scanner.nextLine(); // limpia el buffer para seguir leyendo
                c--; // repetimos la iteración para que cuente como número válido
            }
        }

        if (CantPar > 0) {
            PromedPar = SumaPar / CantPar;
            System.out.println("El promedio de los números pares es " + PromedPar);
        } else {
            System.out.println("No se ingresaron números pares.");
        }

        if (CantImpar > 0) {
            PromedioImpar = SumaImpar / CantImpar;
            System.out.println("El promedio de los números impares es " + PromedioImpar);
        } else {
            System.out.println("No se ingresaron números impares.");
        }

        System.out.println("La cantidad de ceros ingresados es " + Cceros);
    
scanner.close();

    }
}