import java.util.Scanner;

public class cinema {
        public static void main(String[] args) throws Exception{
             Scanner scanner = new Scanner(System.in);
        
        System.out.print("digite sua idade:");
        int idade = scanner.nextInt();
        if ( idade < 18) {
            System.out.println("entrada proibida para menores de 18 anos !");

        } else{
             System.out.println("maior de 18,entrada permitida");
            }
            System.out.println("BEM VINDO!");


        }

    
}
