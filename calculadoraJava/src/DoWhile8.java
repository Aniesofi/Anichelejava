import java.util.Scanner;

public class DoWhile8 {
    public static void main(String[] args) {
        Scanner ler =  new Scanner(System.in);
        long num,temp;
        long contador = 0;
        
         do{
            System.out.println("digite um número inteiro positivo:");
            while(!ler.hasNextLong()){
                System.out.println("isso não é um número, tente novamente:");
                ler.next();
                System.out.print("digite novamente um número inteiro:");

            }
            num = ler.nextLong();
          }while(num <= 0);
          temp = num;
          do{
            temp /=10;
            contador++;
          }while (temp !=0);
          System.out.println(("o numero "+num+" possui "+contador+" digíto(s)! "));
          ler.close();


    }
}
