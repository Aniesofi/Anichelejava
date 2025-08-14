public class Matrizes1 {
    public static void main(String[] args) {

        
        int soma = 0;
        int i, j;
        int [][] matriz = 
        { {1,2},
        {1,2} };

         for(i = 0; i<matriz.length; i++){
            for(j = 0; j<matriz.length; j++){
                soma += matriz[i][j] ;
            }
        }


        System.out.println(soma);

           
        

        
    }
}
