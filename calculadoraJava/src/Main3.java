import java.util.ArrayList;
import java.util.Arrays;
public class Main3 {
    public static void main(String[] args) {
    ArrayList numeros = new ArrayList<>();
    
    numeros.add(5);
    numeros.add(8);
    numeros.add(10);

    

      System.out.println("tamanho da lista:" +numeros.size());
      numeros.remove(Integer.valueOf(8));
      System.out.println("primeiro número da lista:"+ numeros.get(0));

      System.out.println("lista atual:" +numeros);

        
    }
}
