import java.util.Scanner;
public class arrey2 {
    public static void main(String[] args) {
         Scanner ler = new Scanner(System.in);

         int [] num = new int[3];

         System.out.print("entre com o primeiro valor:");
         num[0] = ler.nextInt();
          System.out.print("entre com o segundo valor:");
         num[1] = ler.nextInt();
          System.out.print("entre com o terceiro valor:");
         num[2] = ler.nextInt();

         if (num[0] > num[1] && num[0] > num[2]){
            if (num[1] > num[2]){
                System.err.println(num[0]+">" +num[1]+">"+num[2]);

            }else if (num[2] > num[0]){
                 System.err.println(num[1]+">" +num[2]+">"+num[0]);
            }else {
                System.out.println("você digitou um valor inválido");
            }
         }
         if (num[2] > num[1] && num[2] > num[1]){
             if (num[1] > num[0]){
                System.err.println(num[2]+">" +num[1]+">"+num[0]);

            }else if (num[0] > num[1]){
                 System.err.println(num[2]+">" +num[0]+">"+num[1]);
            }else {
                System.out.println("você digitou um valor inválido");
            }
             }
         if (num[1] > num[0] && num[0] > num[1]){
             if (num[0] > num[1]){
                System.err.println(num[1]+">" +num[0]+">"+num[2]);

            }else if (num[2] > num[0]){
                 System.err.println(num[1]+">" +num[2]+">"+num[0]);
            }else {
                System.out.println("você digitou um valor inválido");
            }



        
    }
    ler.close();
    }
}
