import java.util.Scanner;

public class DoWhile5 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        int escolha, num1, num2;

        
            System.out.println(" digite o valor da operação (\n1. somar \n2. subtrair \n3. 0sair)");
            escolha = ler.nextInt();
        
        do{
            if(escolha ==1){
                System.out.println("soma selecionada. Escolha o primeiro valor:");
                num1 = ler.nextInt();
                System.out.println(" Escolha o segundo valor:");
                num2 = ler.nextInt();
                System.out.println("resultado: + (num1+num2)");
            }
            else if (escolha ==2){
                 System.out.println("subtração selecionada. Escolha o primeiro valor:");
                num1 = ler.nextInt();
                System.out.println(" Escolha o segundo valor:");
                num2 = ler.nextInt();
                System.out.println("resultado: + (num1-num2)");

            }
            else {
                System.out.println("operação inválida. tente novamente.");
            }

        
        }while(escolha != 0);
        System.out.println("programa encerrado.");
        ler.close();

        
    }
}
