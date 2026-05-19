package Matrices;

import java.util.Scanner;

public class EA2_Valentina {

    // VARIABLES GLOBALES
    static int[] vector;
    static int[][] matriz1;
    static int[][] matriz2;
    static int[][] matriz3;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. INGRESO DE DATOS
        System.out.print("Ingrese el tamaño del vector: ");
        int tamanioVector = sc.nextInt();

        System.out.print("Ingrese el tamaño de la matriz NxN: ");
        int n = sc.nextInt();

        vector = new int[tamanioVector];
        matriz1 = new int[n][n];
        matriz2 = new int[n][n];
        matriz3 = new int[n][n];

        // Llenar vector
        System.out.println("\nIngrese los elementos del vector:");
        for (int i = 0; i < vector.length; i++) {
            System.out.print("Elemento " + (i + 1) + ": ");
            vector[i] = sc.nextInt();
        }

        // Llenar matriz
        System.out.println("\nIngrese los elementos de la matriz:");
        for (int i = 0; i < matriz1.length; i++) {
            for (int j = 0; j < matriz1[i].length; j++) {
                System.out.print("Posición [" + i + "][" + j + "]: ");
                matriz1[i][j] = sc.nextInt();
            }
        }

        // 2. BUSCAR ELEMENTOS DEL VECTOR EN LA MATRIZ
        int encontrados = 0;

        System.out.println("\nBusqueda de elementos:");

        for (int i = 0; i < vector.length; i++) {
            boolean encontrado = false;

            for (int fila = 0; fila < matriz1.length; fila++) {
                for (int col = 0; col < matriz1[fila].length; col++) {

                    if (vector[i] == matriz1[fila][col]) {
                        System.out.println("Numero " + vector[i]
                                + " encontrado: Posicion en vector "
                                + i + ", posicion en matriz "
                                + fila + "," + col);

                        encontrados++;
                        encontrado = true;
                    }
                }
            }

            if (!encontrado) {
                System.out.println("Numero " + vector[i] + " no existe en la matriz.");
            }
        }

        if (encontrados > 0) {
            System.out.println("\nCantidad encontrados: " + encontrados);
        } else {
            System.out.println("\nNingun numero del vector existe en la matriz.");
        }

        // 3. MULTIPLICAR MATRIZ POR ESCALAR
        System.out.print("\nIngrese un numero escalar: ");
        int escalar = sc.nextInt();

        for (int i = 0; i < matriz1.length; i++) {
            for (int j = 0; j < matriz1[i].length; j++) {
                matriz2[i][j] = matriz1[i][j] * escalar;
            }
        }

        // 4. SUMAR MATRIZ1 + MATRIZ2
        for (int i = 0; i < matriz1.length; i++) {
            for (int j = 0; j < matriz1[i].length; j++) {
                matriz3[i][j] = matriz1[i][j] + matriz2[i][j];
            }
        }

        // 5. MOSTRAR VECTOR
        System.out.println("\nVector:");
        for (int i = 0; i < vector.length; i++) {
            System.out.print(vector[i] + " ");
        }

        // Mostrar matriz1
        System.out.println("\n\nMatriz 1:");
        mostrarMatriz(matriz1);

        // Mostrar matriz2
        System.out.println("\nMatriz 2 (multiplicada por escalar):");
        mostrarMatriz(matriz2);

        // Mostrar matriz3
        System.out.println("\nMatriz 3 (suma de matriz1 + matriz2):");
        mostrarMatriz(matriz3);

        // 6. VALIDAR SI TODOS LOS NUMEROS DEL VECTOR SON POSITIVOS
        boolean positivos = true;

        for (int i = 0; i < vector.length; i++) {
            if (vector[i] < 0) {
                positivos = false;
            }
        }

        if (positivos) {
            System.out.println("\nTodos los numeros del vector son positivos.");
        } else {
            System.out.println("\nHay numeros negativos en el vector.");
        }

        // 7. VALIDAR SUMA DE MATRIZ
        int suma = 0;

        for (int i = 0; i < matriz1.length; i++) {
            for (int j = 0; j < matriz1[i].length; j++) {
                suma += matriz1[i][j];
            }
        }

        System.out.print("\nIngrese un numero para comparar con la suma de la matriz: ");
        int comparar = sc.nextInt();

        if (suma > comparar) {
            System.out.println("La suma de la matriz (" + suma + ") es mayor.");
        } else {
            System.out.println("La suma de la matriz (" + suma + ") no es mayor.");
        }

        sc.close();
    }

    // METODO PARA MOSTRAR MATRICES
    public static void mostrarMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
}