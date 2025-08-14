import java.util.Scanner;
public class Exercicio2 {
    public static void main(String[] args) throws Exception{
        int soma = 0;
        int contador = 0;
        int numero, divisao;

         System.out.print("digite um número inteiro positivo:");
        numero = ler.nextInt();

         while(contador <= numero){
            divisao = contador %2;
            if (divisao == 0) {
                soma += contador;

            }
            resultado++;
            
        }
         System.out.println("A soma dos números pares de 0 até" +numero+" é:"+ soma);
         ler.close();

    } 
}
