package Exercises;

import java.util.*;

public class FunctionExercises2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Ordenar el código
        System.out.println("Elige ejercicios: 1, 2, 3, 4, 5, 6, 7, 8: ");
        int opcion = sc.nextInt();
        sc.nextLine(); // Limpiando el buffer
        switch (opcion) {
            case 1 -> {
                // 1. Crea un método que reciba un array de enteros y devuelva el número más grande.
                int resultadoEj1 = recibirNumArrayYDevolverNumGrande(sc);
                System.out.println("Ejercicio1. El número más grande es " + resultadoEj1);
            }
            case 2 -> {
                // 2. Escribe un método que reciba un array de enteros y devuelva cuántos de sus elementos son números pares.
                int resultadoEj2 = recibirNumArrayYDevolverNumPares(sc);
                System.out.println("Son pares los siguientes números " + resultadoEj2);
            }
            case 3 -> {
                // 3. Implementa un método que reciba un número entero y devuelva true si es primo, false si no lo es.
                System.out.println("Dame un número entero");
                int numEj3 = sc.nextInt();
                boolean resultadoEj3 = recibirNumYSaberSiPrimoONo(numEj3);
                if(resultadoEj3) { // Dependiendo del retorno nos dará diferentes impresiones por pantalla
                    System.out.println("Es primo");
                }else {
                    System.out.println("No es primo");
                }
            }
            case 4 -> {
                // 4. Crea un método que reciba un array de enteros y devuelva un nuevo array con los elementos en orden inverso.
                String resultadoEj4 = recibirNumArrayYDevolverArrayInverso(sc);
                System.out.println("Ejercicio4. El array invertido: " + resultadoEj4);
            }
            case 5 -> {
                // 5. Escribe un método que reciba un número entero positivo y devuelva la suma de todos sus dígitos.
                int resultadoEj5 = recibirNumEnteroYDevolverSumaTodoDig(sc);
                System.out.println(resultadoEj5);
            }
            case 6 -> {
                // 6. Crea un método que reciba una cadena de texto y devuelva true si es un palíndromo (se lee igual al derecho y al revés, ignorando mayúsculas).
                System.out.println("Dame una palabra: ");
                String palindromo = sc.nextLine();
                boolean resultadoEj6 = saberSiEsPalindromo(palindromo);
                if (resultadoEj6) {
                    System.out.println("Es un palíndromo");
                }else {
                    System.out.println("No es un palíndromo");
                }
            }
            case 7 -> {
                // 7. Implementa un método que reciba un array de enteros y un valor entero, y devuelva el índice de la primera aparición de ese valor, o -1 si no está presente.
                System.out.println("Dame un número, valor inicial: ");
                int num = sc.nextInt();
                int resultadoEj7 = recibirArrayYEntero(sc, num);
                if(resultadoEj7 != -1) {
                    System.out.println("Coinciden. El índice es " + num);
                }else {
                    System.out.println("No coinciden. -1");
                }
            }
            case 8 -> {
                // 8. Crea un método que reciba un arrayList de enteros ordenado (puede tener duplicados) y devuelva un nuevo array sin elementos repetidos.
                ArrayList<Integer> resultadoEj8 = recibirArrayListYDevolverSinDuplicados(sc);
                System.out.println("Elementos sin duplicados " + resultadoEj8);
            }
            default -> System.out.println("Error.");
        }
    }

    /**
     *
     * @param sc, parámetro para poder leer los datos.
     * @return mayor, devolver el número más grande.
     */

    public static int recibirNumArrayYDevolverNumGrande(Scanner sc) {

        // Crear un array vacío, pero con la cantidad de índices que puede contener
        int[] arrayNum = new int[5];
        // Hacer un bucle for para ir guardando los nuevos parámetros
        for(int i = 0; i < arrayNum.length; i++) {
            System.out.println("Ejercicio1. Dame un número");
            int n = sc.nextInt();
            arrayNum[i] = n; // Para ir guardando los valores
        }
        // Ahora vamos a sacar el número más grande
        int mayor = arrayNum[0]; // Vamos a declarar e inializar el variable desde el primer índice.
        for(int i = 1; i < arrayNum.length; i++) { // Recorrer el array
            if(arrayNum[i] > mayor){ // Si encontramos un número más grande entonces hacemos un cambio de valor
                mayor = arrayNum[i]; // Nuevo valor
            }
        }

        String intString = Arrays.toString(arrayNum); // Hacemos una conversión porque de lo contrario no sería entendible para los ojos humanos
        System.out.println("Aquí está tu lista de array " + intString);
        return mayor;
    }

    /**
     *
     * @param sc, parámetro para poder leer los datos.
     * @return contadorDeCuantosSonPares, saber cuántos pares hay
     */
    public static int recibirNumArrayYDevolverNumPares(Scanner sc) {
        // Declarar array sin valores, pero con índices previstos
        int[] array = new int[5];
        // Usar un bucle for para ir guardando los valores
        for(int i = 0; i < array.length; i++) {
            System.out.println("Dame un número");
            int n = sc.nextInt();
            array[i] = n; // Ir guardando los valores

        }

        int contadorDeCuantosSonPares = 0;
        // Recorrer el bucle de array e ir sacando números pares por pantalla
        for(int i = 0; i < array.length; i++) {
            int valor = array[i]; // Hacemos que en valor sea igual al índice del array
            // Sacando números pares
            if (valor % 2 == 0) {
                System.out.println("El número " + valor + " es un número par");
                contadorDeCuantosSonPares++;
            }else {
                System.out.println("El número " + valor + " no es un número par");
            }
        }

        String arrayPorPantalla = Arrays.toString(array);
        System.out.println(arrayPorPantalla);

        return contadorDeCuantosSonPares;
    }

    /**
     *
     * @param num3, dato del usuario para procesar
     * @return boolean esPrimo
     */

    public static boolean recibirNumYSaberSiPrimoONo(int num3) {
        boolean esPrimo = true; // Declarar una variable e inicializar en "True", eso lo suponemos hasta que se demuestre lo contrario
        // Bucle while para ir sacar si es primo o no
        if (num3 < 2) {
            return esPrimo = false;
        }
        int i = 2;
        while(i < num3 && esPrimo) {
            if(num3 % i == 0) {
                esPrimo = false;
            }
            i++; // Pasar al siguiente número
        }
        return esPrimo;
    }

    public static String recibirNumArrayYDevolverArrayInverso(Scanner sc) {
        // Creando una array
        int[] array = new int[8];
        // Usar bucle for para meter datos al array
        for(int i = 0; i < array.length; i++) {
            System.out.println("Dame un número: ");
            int n = sc.nextInt();
            array[i] = n;
        }

        // Vamos a crear una variable e ir guardando dentro
        int[] numeros = new int[array.length];
        // Ahora vamos a hacer un array invertido
        for(int i = 0; i < array.length; i++) {
            numeros[i] = array[array.length - 1 - i]; // Para invertir un array
            /*
            1ª 08 - 1 - 0 = 7numeros[0] = array[7] (último elemento)
            2ª 18 - 1 - 1 = 6numeros[1] = array[6]
            3ª 28 - 1 - 2 = 5numeros[2] = array[5]
            ............
            7ª 68 - 1 - 6 = 1numeros[6] = array[1]
            8ª 78 - 1 - 7 = 0numeros[7] = array[0] (primer elemento)
             */
        }
        return Arrays.toString(numeros);
    }

    public static int recibirNumEnteroYDevolverSumaTodoDig(Scanner sc) {
        System.out.println("Dame un número: ");
        int numero = sc.nextInt();
        int suma = 0;
        while(numero > 0) {
            int digito = numero % 10;  // Obtenemos el último dígito
            suma += digito;             // Lo sumamos
            numero = numero / 10;       // Eliminamos el último dígito
        }
        return suma;
    }

    public static boolean saberSiEsPalindromo(String palabra) {
        String textoLimpio = palabra.replace(" ", "").toLowerCase(); // Del texto original, modificamos haciéndolo más "limpio" y lo guardamos en un variable nuevo.

        // Comparar desde los extremos hacia el centro
        int izquierda = 0; // Empezamos desde el índice 0
        int derecha = textoLimpio.length() - 1; // Empezamos desde el último índice

        while(izquierda < derecha) { /* Será así porque vamos a comparar hasta la mitad, ejemplo:
        r e c o n o c e r
        ↑               ↑
        izq=0        der=8
        */
            if(textoLimpio.charAt(izquierda) != textoLimpio.charAt(derecha)) { // Comparar uno por uno, en caso de ser contrario retornamos false y salimos del bucle y de la condicional
                return false;  // No es palíndromo
            }
            izquierda++; // Pasamos el siguiente
            derecha--; // Pasamos al anterior
        }

        return true;  // Es palíndromo
    }

    public static int recibirArrayYEntero(Scanner sc, int valor) {
        int[] numeros = new int[5];
        for(int i = 0; i < numeros.length; i++) { // Ir insertando valores al array
            System.out.println("Dame un número: ");
            int n = sc.nextInt();
            numeros[i] = n;
        }

        //Buscar el valor si aparece o no en el array
        for(int i = 0; i < numeros.length; i++) {
            if(numeros[i] == valor){
                return i;
            }
        }

        return -1;
    }

    public static ArrayList<Integer> recibirArrayListYDevolverSinDuplicados(Scanner sc) {
        // Declarar un variable de ArrayList
        ArrayList<Integer> numeros = new ArrayList<>();
        // Pedir datos al usuario
        System.out.println("¿Cuántas cantidades quieres meter?");
        int cantidad = sc.nextInt();
        // Como ya tenemos la cantidad de números ahora vamos a hacer un bucle for para ir metiendo los valores a numeros
        for(int i = 0; i < cantidad; i++) {
            System.out.println("Dame un número:");
            int n = sc.nextInt();
            numeros.add(n);
        }
        HashSet<Integer> numerosSinDuplicados = new HashSet<>(numeros); // Eliminando duplicados

        // Volver otra vez a arrayList
        ArrayList<Integer> resultado = new ArrayList<>(numerosSinDuplicados);
        Collections.sort(resultado); // Ordenar
        return resultado;
    }
}
