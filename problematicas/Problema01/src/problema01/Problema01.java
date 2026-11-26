/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema01;

import java.util.Scanner;
import java.util.Locale;

/**
 *
 * @author SALASC
 */
public class Problema01 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        boolean seguir = true;
        String nombre;
        String posicion;
        int edad;
        double estatura;
        double promedioEdad = 0;
        double promedioEstatura = 0;
        int contador = 0;
        double acumulador1 = 0;
        double acumulador2 = 0;
        String informe = "LISTADO DE JUGADORES\n";
        String informe2 = "Las edades ingresadas son:\n";

        while (seguir == true) {
            System.out.println("Ingrese el nombre del jugador");
            nombre = entrada.nextLine();

            System.out.printf("Ingrese la posicion de %s\n", nombre);
            posicion = entrada.nextLine();

            System.out.printf("Ingrese la edad de %s\n", nombre);
            edad = entrada.nextInt();

            acumulador1 = acumulador1 + edad;

            System.out.printf("Ingrese la estatura de %s\n", nombre);
            estatura = entrada.nextDouble();

            acumulador2 = acumulador2 + estatura;

            contador = contador + 1;

            informe = String.format("%s %d. %s -%s-, edad %d, "
                    + "estatura %.2f\n",
                    informe, contador, nombre, posicion,
                    edad, estatura);

            informe2 = String.format("%s %d\n", informe2, edad);

            String salir;

            entrada.nextLine();

            System.out.println("Desea ingresar mas jugadores, ingrese si.");
            salir = entrada.nextLine();
            if (!salir.equals("si")) {
                seguir = false;
            }

        }

        promedioEdad = acumulador1 / contador;
        promedioEstatura = acumulador2 / contador;

        informe = String.format("%s%sPromedio de edades: %.2f\n"
                + "Promedio de estaturas: %.2f\n",
                informe, informe2, promedioEdad, promedioEstatura);

        System.out.printf("%s\n", informe);

    }

}
