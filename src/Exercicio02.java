import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a quantidade de elementos: ");
        int n = sc.nextInt();

        int[] array = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Digite o elemento " + (i+1) + ": ");
            array[i] = sc.nextInt();
        }

        int Palindromo = 1;

        for (int i = 0; i < n / 2; i++) {
            if (array[i] != array[n - 1 - i]) {
                Palindromo = 0;
                break;
            }
        }

        if (Palindromo == 1) {
            System.out.println("é palíndromo");
        } else {
            System.out.println("não é palíndromo");
        }
    }
}