import java.util.Scanner;
public class Exercicio3 {
   public static void main(String[] args) throws Exception {
      Scanner ler = new Scanner(System.in);
      int num;
      int numScreto = 7;

      System.out.print("tente adivinhar o número secreto:");
      num = ler.nextInt();

      while (num != numSecreto){
         if(num > numSecreto){
            System.out.print(" o número secreto é:");
         }
         else if (num < numSecreto){
            System.out.print(" o número secreto é maior!");
         }
         System.out.print(" você digitou um número errado, tente novamente:");
         num = ler.nextInt();
      }
      
      System.out.println(" parabéns você acertou o número secredto!");
      ler.close();
   }
}
