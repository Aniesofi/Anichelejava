public class MatrizEx5 {
    public static void main(String[] args) {
        int[][] matrizA = {{1, 2, 3}, {4, 5, 6}};
        int[][] matrizB = {{7, 8}, {9, 10}, {11, 12}};
        int[][] resultado = new int[2][2];
        int i, j, k;

        if (matrizA[0].length != matrizB.length) {
            System.out.println("Não é possivel multiplicar as matrizes. O numero de colunas e linhas devem ser iguais! ");
            return;
        }
        for (i = 0; i < matrizA.length;i++) {
            for (j = 0;j <matrizB[0].length;j++) {
                for (k = 0;k<matrizB.length;k++) {
                    resultado[i][j] += matrizA[i][k] * matrizB[k][j];
                }
            }
        }

        System.out.println("matriz resultante:");
        for(i = 0; i < resultado.length; i++){
            for(j = 0; j < resultado[0].length; j++){
                System.out.print(resultado[i][j]+ " ");
            }
            System.out.println("");
        }

    }
}
