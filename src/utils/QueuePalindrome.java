package utils;

import java.util.ArrayDeque;
import java.util.Queue;

public class QueuePalindrome {
     public boolean isPalindrome(String texto) {
        Queue<Character> cola = new ArrayDeque<>();

        for (int i = texto.length() - 1; i >= 0; i--) {
            cola.add(texto.charAt(i));
        }

        String invertido = "";

        while (cola.isEmpty() == false) {
            invertido += cola.poll();
        }

        if (texto.equals(invertido)) {
            return true;
        } else {
            return false;
        }
    }
}
