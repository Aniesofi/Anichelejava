import java.util.ArrayList;
public class Main2 {
    public static void main(String[] args) {
        ArrayList listaDeTarefas = new ArrayList<>();
        boolean temAlgo;
        String segundoItem;
        

        listaDeTarefas.add("estudar java");
        listaDeTarefas.add("ler livro");
        listaDeTarefas.add("fazer exercícios");
        segundoItem = (String) listaDeTarefas.get(1);
        listaDeTarefas.remove("estudar java");
        temAlgo = listaDeTarefas.contains("ler livro");

         System.out.println("contém 'ler livro'?"+ temAlgo);
         System.out.println("segundo item da lista:" +segundoItem);
         System.out.println("lista completa:" +listaDeTarefas);
        
    }
    
}
