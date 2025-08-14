import java.util.Scanner;

public class arrey4 {
    public static void main(String[] args) {
        Scanner ler =  new Scanner(System.in);

        double [] notas = new double[4];
        int i;
        double total = 0;

        for (i = 0; i < 4; i++){
            System.out.print("digite uma nota:");
            notas[i] = ler.nextDouble();
            total += notas[i];
        }
            System.out.println("sua média é:"+(total/i));
            ler.close();
        


        
    }
}
