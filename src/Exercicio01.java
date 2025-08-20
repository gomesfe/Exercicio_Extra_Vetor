import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a quantidade de elementos: ");
        int n = sc.nextInt();

        int[] array = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Digite o elemento " + (i+1) + ": ");
            array[i] = sc.nextInt();
        }


        if (n == 1) {
            System.out.println("é serrilhado");
            return;
        }

        int alterna = 1;


        int menor = 0;
        if (array[0] < array[1]) {
            menor = 1;
        } else if (array[0] > array[1]) {
            menor = 0;
        } else {
            alterna = 0;
        }

        for (int i = 1; i < n - 1; i++) {
            if (array[i] == array[i+1]) {
                alterna = 0;
                break;
            }
            int atualMenor = 0;
            if (array[i] < array[i+1]) {
                atualMenor = 1;
            } else if (array[i] > array[i+1]) {
                atualMenor = 0;
            }

            if (atualMenor == menor) {
                alterna = 0;
                break;
            }
            menor = atualMenor;
        }

        if (alterna == 1) {
            System.out.println("é serrilhado");
        } else {
            System.out.println("não é serrilhado");
        }
    }
}