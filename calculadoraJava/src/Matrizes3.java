public class Matrizes3 {
    public static void main(String[] args) {
        
    
    int[][] matriz = {{1,2,3}, {4,5,6}};
    int numeroDeLinhas = matriz.length;
    int numeroDeColunas = matriz[0].length;
    int [][] matrizTransposta = new int[numeroDeColunas][numeroDeLinhas];
    int linha, coluna;

    for(linha = 0; linha < numeroDeLinhas; linha++){
        for(coluna = 0; coluna < numeroDeColunas; coluna++){
            matrizTransposta[coluna][linha] = matriz[linha][coluna];
        }
    }
    System.out.println("matriz:");
     for(linha = 0; linha < matriz.length; linha++){
        for(coluna = 0; coluna < matriz[linha].length; coluna++){
            System.out.println(matriz[linha][coluna]+" ");
        }
         System.out.println();
    }
     System.out.println("matriz transposta:");
      for(linha = 0; linha < matrizTransposta.length; linha++){
        for(coluna = 0; coluna < matrizTransposta[linha].length; coluna++){
            System.out.println(matrizTransposta[linha][coluna]+" ");
        }
         System.out.println();
    }
     
  }
}
