import java.util.Scanner;
public class DoWhile9 {
    public static void main(String[] args) {
        Scanner ler =  new Scanner(System.in);
        int idade;

        
        do{
             System.out.print("digite sua idade:");
             idade = ler.nextInt();


        }while(idade <= 0 || idade >= 120);
        System.out.println("você digitou sua idade real!");
        System.out.println("fim do programa!");
        ler.close();
            
    }
}
