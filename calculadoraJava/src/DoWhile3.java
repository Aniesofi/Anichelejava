import java.util.Scanner;

public class DoWhile3 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        
        int num;
        int soma = 0;

         do{
            System.out.print("digite um número (0 para sair):");
            num = ler.nextInt();
            soma += num;
            

        }while(num != 0);
         System.out.println("a soma total é:" +soma);
         ler.close();
    }
}
