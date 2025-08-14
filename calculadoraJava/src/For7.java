public class For7 {
    public static void main(String[] args) {
        
        int atual = 1;
        int anterior = 1;
        int sobra, i;

        for(i = 1; i <= 10; i++){
            System.out.println(atual);
            sobra = atual;
            atual += anterior;
            anterior =sobra;
        }
    }
}
