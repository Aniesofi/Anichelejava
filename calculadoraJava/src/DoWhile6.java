import java.util.Scanner;

public class DoWhile6 {
    private static final int NUMERO_SECRETO = 7;
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int tentativa;
        int contador = 0;
        boolean acertou = false;

        System.out.println("digite seu palpite (0 á 10):");
        tentativa = ler.nextInt();
        contador++;

        do{

        if(tentativa < 1 || tentativa >10){
            System.out.println("por favor, digite um número entre 1 e 10:");
            tentativa = ler.nextInt();

        }else if (tentativa < NUMERO_SECRETO){
            System.out.println("o número secreto é maior!");
             System.out.println("por favor, digite um número entre 1 e 10:");
            tentativa = ler.nextInt();

        }else if (tentativa > NUMERO_SECRETO){
             System.out.println("o número secreto é menor!");
             System.out.println("por favor, digite um número entre 1 e 10:");
            tentativa = ler.nextInt();


        }
         else {
            acertou = true;
                System.out.println("parabéns você acertou o número secreto em" +contador+"tentativas");
            }

    }while(!acertou);
     
        ler.close();
    }
}
