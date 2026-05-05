import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.print("Digite o valor a ser fatorado: ");
        int n = ler.nextInt();
        int fatorial = 1;

        for(int i = 1;i <=n;i++){
            fatorial*=i;
            System.out.println(fatorial);
        }
    }
}

