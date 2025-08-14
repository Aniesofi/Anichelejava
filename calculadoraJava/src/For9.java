import java.util.Scanner;

public class For9 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        int n;
        int primo;

        System.out.print("digite um número á ser verificado:");
        n = ler.nextInt();
        primo = n % 2;


          for(;primo != 0 || n == 2;){
            
            System.out.println(n+ " é um número primo!");
            if (primo == 0 && n != 2){
                System.out.println(n + "não é primo!");
            }
            break;
        }
        ler.close();
    }
}
