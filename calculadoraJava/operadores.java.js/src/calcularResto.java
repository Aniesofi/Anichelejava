import java.util.Scanner;

public class calcularResto { 
     public static void main(String[] args){
             Scanner ler = new Scanner(System.in);
             int x, comp;
            
     System.out.print("digite um numero:");
        x  = ler.nextInt();

        comp = x % 2;
        if (comp == 0 ) {
            System.out.println("o número é par!");
        }
        else{
             System.out.println("o número é ímpar!");

            }
            ler.close();

        }
    
}
