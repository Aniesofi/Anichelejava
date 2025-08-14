import java.util.Scanner;

public class DoWlhile10 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int contador = 0;
        int tabuada, resultado;
        char  saida = 's';

        while (saida != 's' || saida!= 'S'){

         System.out.print("digite um número,para visualizar sua tabuada:");
         tabuada = ler.nextInt();


        do{
            resultado = tabuada*contador;
            System.out.println(contador+ "x" +tabuada+ "="+resultado);
            contador++;


        }while(contador <=10);
         System.out.println("digite s para continuar e n para sair:");
         contador = 0;
         saida = ler.next().charAt(0);
        ler.close();
        }
    }
}
