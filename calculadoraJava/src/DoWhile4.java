
import java.util.Scanner;

public class DoWhile4 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        float nota, media;
        float total = 0;
        int contador = 0;

        do{

         System.out.println ("entre com a nota:");
            nota = ler.nextFloat();
            if(nota >=0 && nota <=10){

            contador++;
            total += nota;
            }
        }while(nota >=0 && nota <= 10);
        contador--;
        media = total/contador;
        System.out.println("sua média é:"+media);
        ler.close();

    }
}
