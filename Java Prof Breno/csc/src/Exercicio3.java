import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) throws Exception {
        Scanner ler=new Scanner(System.in);
        System.out.print("Digite um número");
        int tabuada = ler.nextInt();
        
        for(int i = 10; i >= 0;i--){
            System.out.println(i+" X "+tabuada+" = "+(i*tabuada));
    }

}
}
