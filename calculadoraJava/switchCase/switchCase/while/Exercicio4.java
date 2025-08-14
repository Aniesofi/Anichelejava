import java.util.Scanner;
public class Exercicio4 {
     public static void main(String[] args) throws Exception {
        Scanner ler = new Scanner(System.in);
        int numDeEntrada;

         System.out.print("digite um número de 1 à 5:");
         numDeEntrada = ler.nextInt();

        while (numDeEntrada <= 0 || numDeEntrada >= 6){
                System.out.println("você digitou um número inválido!");
                System.out.print("digite um número de 1 à 5:");
                numDeEntrada = ler.nextInt();
        }
                 System.out.println("você digitou um número válido!");
                 ler.close();

        
    }
    
}
