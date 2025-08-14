import java.util.Scanner;
public class Exercicio1 {
    public static void main(String[] args) throws Exception {
        Scanner ler = new Scanner(System.in);
        int n1, n2, op;


        System.out.print("digite o primeiro número:");
        n1 = ler.nextInt();
         System.out.print("digite o segundo número:");
        n2 = ler.nextInt();
         System.out.println("\n digite 1 p/ soma \n digite 2 p/ divisão \n digite 3 p/ subtração \n digite 4 p/ multiplicação \n--------->");
        op = ler.nextInt();

        switch (op) {
            case 1:
            
            System.out.println("a soma tem o resultado de " +(n1+n2));
            break;

            case 2:

             System.out.println("a divisão tem o resultado de " +(n1/n2));
             break;
             case 3:

              System.out.println("a subtração tem o resultado de " +(n1-n2));
              break;
            case 4:
                System.out.println("a multiplicação tem o resultado de " +(n1*n2));
                break;
        
            default:
             System.out.println("operador inválido! ");
             

                break;
        }
        ler.close();
    }
}
