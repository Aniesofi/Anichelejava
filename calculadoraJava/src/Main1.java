import java.util.ArrayList;
public class Main1 {
    public static void main(String[] args) {
        ArrayList listaDeCompras = new ArrayList<>();
        String primeiroItem;
        int tamanho;
        boolean temAlgo;

        listaDeCompras.add("maçãs");
        listaDeCompras.add("bananas");
        listaDeCompras.add("leite");
        listaDeCompras.remove("maçãs");
        primeiroItem = (String) listaDeCompras.get(1);
        tamanho = listaDeCompras.size();
        temAlgo = listaDeCompras.contains("mussarela");
        

        System.out.println(listaDeCompras.get(0));
        System.out.println(primeiroItem);
        System.out.println("itens da lista" + tamanho);
        System.out.println("contem"+ temAlgo);

        if(temAlgo = true){
            System.out.println("contem mussarela");

        }else{
            System.out.println("não contem produto");
        }

    }
}
