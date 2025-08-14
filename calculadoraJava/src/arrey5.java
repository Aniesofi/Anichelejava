import java.util.Scanner;

public class arrey5 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        String [] nomes = {"Ana", "Bruno", "Carlos", "Daniela", "Eduardo"};
        String busca;
        boolean encontro = false;
        int i;

         
        System.out.print("entre com um nome para ser verificado:");
        busca = ler.nextLine();

        for (i = 0; i <nomes.length; i++){
             if (nomes[i] == busca){
                encontro = true;
                break;
             }
      
        }
        System.out.println(encontro ? "achou!" : "não achou!");
        ler.close();
        

    }
}
