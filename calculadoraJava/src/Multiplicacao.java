

    
import java.util.Scanner;

public class Multiplicacao {
    public static void main(String[]args){
        var entrada = new Scanner(System.in);
double n1,n2,resultado;
        System.out.print("Primeiro número");
        n1 = entrada.nextDouble();
        System.out.print("Segundo número");
        n2 = entrada.nextDouble();
        resultado = n1*n2;
        System.out.println(n1+"*" +n2+ "="+resultado);
        entrada.close();
    }
}

