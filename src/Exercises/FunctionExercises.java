package Exercises;

import java.util.*;

public class FunctionExercises {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // 1. Crea una función que imprima "¡Te doy la bienvenida al curso de Java desde cero!".
        bienvenidaAlCurso();
        // 2. Escribe una función que reciba un nombre como parámetro y salude a esa persona.
        recibirNombre(sc);
        // 3. Haz un método que reciba dos números enteros y devuelva su resta.
        System.out.println("Ejercicio3. Dame dos números enteros en orden: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        numerosEnterosResta(a,b);
        // 4. Crea un método que calcule el cuadrado de un número (n * n).
        System.out.println("Ejercicio4. Dame un número entero");
        int c = sc.nextInt();
        numerosCuadrado(c);
        // 5. Escribe una función que reciba un número y diga si es par o impar.
        System.out.println("Ejercicio5. Dame un número: ");
        int d = sc.nextInt();
        numeroParImpar(d);
        // 6. Crea un método que reciba una edad y retorne true si es mayor de edad (y false en caso contrario).
        System.out.println("Ejercicio6. Dame tu edad: ");
        int e = sc.nextInt();
        saberMayorMenorEdad(e);
        // 7. Implementa una función que reciba una cadena y retorne su longitud.
        System.out.println("Ejercicio7. Dame una palabra: ");
        sc.nextLine(); // Limpiando el buffer
        String cadenaTexto = sc.nextLine();
        contarCadena(cadenaTexto);
        //  8. Crea un método que reciba un array de enteros, calcula su media y lo retorna.
        int[] numeros = {1,2,3,4,5,6,7,8,8,9};
        double resultadoEj8 = calcularMedia(numeros);
        System.out.println("Ejercicio8. La media total es " + resultadoEj8);
        // 9. Escribe un método que reciba un número y retorna su factorial.
        System.out.println("Ejercicio9. Dame un número entero: ");
        int f = sc.nextInt();
        int resultadoEj9 = retornarFactorial(f);
        System.out.println(resultadoEj9);
        // 10. Crea una función que reciba un ArrayList<String> y lo recorra mostrando cada elemento.
        ArrayList<String> pais = new ArrayList<>(Arrays.asList(
                "España, México, Colombia, Nueva Zelanda"
        ));
        funcionArrayList(pais);
    }

    // 1
    public static void bienvenidaAlCurso() {
        System.out.println("Ejercicio1. ¡Te doy la bienvenida al curso de Java desde cero!");
    }

    // 2
    public static void recibirNombre(Scanner sc) {
        System.out.println("Ejercicio2. ¿Cómo te llamas?");
        String nombre = sc.nextLine();
        System.out.println("Ejercicio2. Encantado de conocerte " + nombre);
    }

    // 3
    public static void numerosEnterosResta(int num1, int num2) {
        int resta;
        resta = num1 - num2;
        System.out.println("El resultado es " + resta);
    }

    // 4
    public static void numerosCuadrado(int numero) {
        int resultado;
        resultado = (int) Math.pow(numero, 2);
        System.out.println("El resultado es " + resultado);
    }

    // 5
    public static void numeroParImpar(int numero) {
        boolean esPar;
        esPar = numero % 2 == 0;
        System.out.println("¿El número es Par? " + esPar);
    }

    // 6
    public static void saberMayorMenorEdad(int numero) {
        boolean esMayor;
        esMayor = numero >= 18;
        System.out.println("¿Es mayor de edad? " + esMayor);
    }

    // 7
    public static void contarCadena(String cadena) {
        int contador = cadena.length();
        System.out.println("Hay un total de " + contador);
    }

    // 8
    public static double calcularMedia(int[] numeros) {
        int suma, cuantoIndicesArray;
        // Vamos a contar la cantidad de índice que hay en este array
        cuantoIndicesArray = numeros.length;
        // Ahora vamos a realizar la suma total que hay
        suma = 0; // Inicializando suma
        for (int n : numeros) {
            suma += n;
        }

        return (double) suma / cuantoIndicesArray;
    }

    // 9
    public static int retornarFactorial(int a) {
        int factorial;
        factorial = 1;
        if (a == 0) {
            System.out.println("Es uno");
        }
        for (int i = a; i >= 1; i--) {
            factorial *= i;
        }

        return factorial;
    }

    public static void funcionArrayList(ArrayList<String> pais) {
        for (String p : pais) {
            System.out.println("Ejercicio10. Estos son los países: " +p);
        }
    }
}
