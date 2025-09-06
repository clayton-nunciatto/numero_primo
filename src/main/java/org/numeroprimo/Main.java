package org.numeroprimo;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o número: ");
        int num = scanner.nextInt();

        double raizQuadrada = Math.sqrt(num);

        int parteInteiraRaiz = (int)raizQuadrada;

        boolean resultado = true;

        for (int i = 2; i <= parteInteiraRaiz; i++) {

            if(num % i == 0){
               resultado = false;
                break;
            }
        }
        if (resultado){
            System.out.println("É um número primo");
        }else{
            System.out.println("Não é um número primo");
        }
    }
}