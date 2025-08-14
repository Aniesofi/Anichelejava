import java.util.Scanner;

public class For10 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
         int n, i, j;

         System.out.print("digite a dimensão do quadrado:");
         n = ler.nextInt();

         for(i = 0; i < n; i++) {
            for (j = 0; j < n; j++ ){
                System.out.print(" * ");
            }
            System.out.println();
         }
    }
}
