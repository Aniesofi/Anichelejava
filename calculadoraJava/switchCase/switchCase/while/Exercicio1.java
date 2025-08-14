import java.util.Scanner;;
public class Exercicio1 {
    public static void main(String[] args) throws Exception {
        int num1 = 0;
        int num2;
        Scanner ler = new Scanner(System.in);

        System.err.print("digite o número para iniciar a contagem:");
        num2 = ler.nextInt();

        while(num2 == num1){
            System.out.println("contando regressiva ->" +num1);
            num1 -= 1;

            
        }
    }
}
