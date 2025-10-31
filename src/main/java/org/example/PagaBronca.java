package org.example;

import java.util.Scanner;

public class PagaBronca {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        final int VALOR = 50;
        char respuesta = ' ';
        int contadorBroncas = 1;
        String bronca = "";
        int puntuacionTotal = 0;

        System.out.println("*** BIENVENIDO A LA APP DE BRONCAS ***");
        System.out.println();
        System.out.println("-------------------------------------------");
        System.out.println();

        do {
            System.out.println("Datos de la bronca " + contadorBroncas + ":");
            System.out.println();
            System.out.print("""
                    Selecciona la persona encarada de la bronca:
                        [-]. Profes
                        [-]. Padre
                        [-]. Madre
                        [-]. Monitor (extraescolares)
                        [-]. Suegra
                        Otros
                    -------------------------------------------
                    Elige una opción -->    """);
            System.out.print(" ");
            bronca = teclado.next().toLowerCase();

            switch (bronca){
                case "profes":
                    puntuacionTotal += VALOR * 10;
                    System.out.println("Puntuación de la bronca " + contadorBroncas + ": " + VALOR * 10);
                    break;
                case "padre", "madre":
                    puntuacionTotal += VALOR * 100;
                    System.out.println("Puntuación de la bronca " + contadorBroncas + ": " + VALOR * 100);
                    break;
                case "monitor":
                    puntuacionTotal += VALOR * 5;
                    System.out.println("Puntuación de la bronca " + contadorBroncas + ": " + VALOR * 5);
                    break;
                case "suegra":
                    puntuacionTotal += VALOR * 1000;
                    System.out.println("Puntuación de la bronca " + contadorBroncas + ": " + VALOR * 1000);
                    break;
                default:
                    System.out.println("Bronca no encontrada...");
                    break;
            }

            System.out.println();
            System.out.print("¿Quieres añadir otra bronca? (S/N): ");
            respuesta = teclado.next().toLowerCase().charAt(0);
            contadorBroncas++;
            System.out.println();

        } while (respuesta == 's');


        System.out.println();
        System.out.println("Resultados semanales:");
        System.out.println("-------------------------------------------");
        System.out.println("Puntuación total: " + puntuacionTotal);

        if (puntuacionTotal < 10000){
            System.out.println();
            System.out.println("ESTA SEMANA TE LIBRAS.");
        } else if (puntuacionTotal < 100000) {
            System.out.println();
            System.out.println("ESTA SEMANA MEDIA PAGA.");
        } else {
            System.out.println();
            System.out.println("ESTA SEMANA SIN PAGA.");
        }

    }
}
