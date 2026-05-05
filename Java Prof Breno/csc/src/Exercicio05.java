import java.util.Scanner;
//https://dontpad.com/fordnight/for05 //
public class Exercicio05 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.print("Digite um número para iniciar: ");
        int inicio = ler.nextInt();
        System.out.print("Digite um número para limitar: ");
        int limitador = ler.nextInt();
        System.out.print("Digite um número para a progressão aritmética: ");
        int progressao = ler.nextInt();

        for(int i = inicio;i <= limitador;i+=progressao){
            System.out.print(i+", ");
        }
    }
}

