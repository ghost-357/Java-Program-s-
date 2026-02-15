//Ordem crescente
import java.util.Scanner;
import java.util.Arrays; // Importe esta classe para uma impressão fácil no main

public class Ordem {
    static Scanner dx = new Scanner(System.in);
    static int v[] = {10, 25, 7, 4, 30};

    public static void organizar() {
        int aux;
        int n = v.length;

        // Loop externo: percorre do primeiro ao penúltimo elemento
        for (int i = 0; i < n - 1; i++) {
            // Loop interno: compara elementos adjacentes
            for (int j = 0; j < n - i - 1; j++) {
                // Se o elemento atual for maior que o próximo, eles são trocados
                if (v[j] > v[j + 1]) {
                    aux = v[j];
                    v[j] = v[j + 1];
                    v[j + 1] = aux;
                }
            }
        }
        // Nota: Removi a impressão que estava dentro do loop. 
        // A impressão final é feita no método main após a ordenação completa.
    }

    public static void main(String[] args) {
        System.out.println("Array original: " + Arrays.toString(v));
        organizar();
        System.out.println("Array ordenado (crescente): " + Arrays.toString(v));
    }
}