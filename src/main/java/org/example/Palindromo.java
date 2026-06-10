package org.example;

public class Palindromo {
    public static boolean
    esPalindromo(String texto) {
        if (texto == null){
            return false;
        }

        String limpio = texto.toLowerCase().replaceAll("[^a-z0-9]","");
        int izquierda =0;
        int derecha = limpio.length() - 1;

        while (izquierda < derecha) {
            if (limpio.charAt(izquierda) != limpio.charAt(derecha)) {
                return false;
            }
           izquierda ++;
            derecha --;
        }
        return true;
    }
    public static void
    imprimirResultado(String texto){
        boolean resultado = Palindromo.esPalindromo(texto);
        String alReves = invertirTexto(texto);
        System.out.println(resultado + "-" + alReves);
    }

    public static String
    invertirTexto(String texto){
        String invertido = "";

        for (int i =texto.length() -1; i >= 0; i--){
            invertido += texto.charAt(i);
        }
        return invertido;
    }
}


