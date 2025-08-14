import java.util.Scanner;
public class arrey1 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        int[] num = new int [5];
        int soma = 0;
        int i;

        System.out.print(" digite 5 números inteiros:");

        for (i = 0; i < 5; i++){
            System.out.print("número:"+(i+1)+":");
            num[i] = ler.nextInt();
            soma += num[i];
        }
        System.out.print("\n vetor: [");
        for (i = 0; i < 5; i++){
            System.err.print(num[i]);
            if (i<4){
                System.out.print(",");
            }
        }
        System.err.print("]");
        System.out.println("soma dos elementos:" +soma);
        ler.close();
    }
}
