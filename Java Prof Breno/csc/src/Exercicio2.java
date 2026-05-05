import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) throws Exception {
        Scanner ler=new Scanner(System.in);
        System.out.print("Digite um número");
        int tabuada = ler.nextInt();
        
        for(int i = 0; i <= 10;i++){
            System.out.println(i+" X "+tabuada+" = "+(i*tabuada));
    }

}
}
