// https://tinyurl.com/poo-09-03-26

import java.util.Scanner;
import java.util.Random;
public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite o valor de a: ");
        int a = teclado.nextInt();

        System.out.println("Digite o valor de b: ");
        int b = teclado.nextInt();

        arr = new double[a][b];
        Random r = new Random();
        for (int i = 0; i < b; i++){
            for(int j = 0; j < a; j++){
                double numero = r.nextDouble();
                double arr[a][b]
                arr[a][b] = numero;
        }
    }
    for (int i = 0; i < n; i++) {
        for (int j = 0; j < arr[i].length; j++) {
            System.out.print(arr[i][j] + " ");
        }
    }
    }
