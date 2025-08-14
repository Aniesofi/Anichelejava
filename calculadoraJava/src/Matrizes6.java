import java.util.Scanner;

public class Matrizes6 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        
        int numeroAtual = 0;
        int numeroPosterior = 1;
        

        System.out.print("digite um número para saber a sequência de Fibonacci:");
        int n = ler.nextInt();
        
        System.out.println("\nsequência de Fibonacci com " + n + " tremos:");

        for( int i = 0; i < n; i++){
        System.out.print(numeroAtual + " ");

        int proximo = numeroAtual + numeroPosterior;
        numeroAtual = numeroPosterior;
        numeroPosterior = proximo;
        }

        ler.close();
    }
}
