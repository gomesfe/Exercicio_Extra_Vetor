import java.util.Scanner;

public class Exercicio03 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a quantidade de elementos: ");
        int n = sc.nextInt();

        int[] array = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Digite o elemento " + (i+1) + ": ");
            array[i] = sc.nextInt();
        }

        System.out.print("Digite o valor de k: ");
        int k = sc.nextInt();

        if (n > 0) {
            k = k % n;
            for (int i = 0; i < k; i++) {
                int ultimo = array[n-1];
                int j = n-1;
                while (j > 0) {
                    array[j] = array[j-1];
                    j = j - 1;
                }
                array[0] = ultimo;
            }
        }

        System.out.print("Array após rotação: ");
        int i = 0;
        while (i < n) {
            System.out.print(array[i] + " ");
            i = i + 1;
        }
        System.out.println();
    }
}

