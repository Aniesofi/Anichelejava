import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner ler = new Scanner(System.in);
        int x;
        System.out.print("digite um numero:");
        x = ler.nextInt();
        if ( x>1) {
            System.out.println("a variável é maior que 1 ");

        } 
        else if (x == 1){
            System.out.println("o numero é igual a 1");

            }
        else{
                System.out.println("o número é menor que 1");
            }
            System.out.println("FIM DO PROGRAMA!");

    }
    
}
