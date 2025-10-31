package org.example;

import java.util.Random;

public class SumaDescendente {

    public static void main(String[] args) {

        Random random = new Random();

        int num = random.nextInt(99500)+500;
        int numFinal = 0;

        String numString = Integer.toString(num);

        System.out.println("Suma descendente del número generado: " + num);
        for (int i = 0; i < numString.length(); i++) {
            if (i == numString.length() - 1){
                System.out.print(numString.substring(i) + " = ");
            }else {
                System.out.print(numString.substring(i) + " + ");
            }
            Integer numNuevo = Integer.parseInt(numString.substring(i));
            numFinal += numNuevo;
        }

        System.out.print(numFinal);

    }
}
