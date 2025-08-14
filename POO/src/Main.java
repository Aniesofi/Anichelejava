public class  Main {
    public static void main(String[] args) {
        FormaGeometrica circulo = new Circulo("vermelho", 5.0);
        FormaGeometrica retangulo = new Retangulo("azul", .40, .60);
        FormaGeometrica quadrado = new Quadrado("verde", 4.0, 4.0);
        System.out.println("\n=== detalhes do círculo===");
        circulo.imprimirDetalhes();
        System.out.println("\n=== detalhes do retângulo===");
        retangulo.imprimirDetalhes();
        System.out.println("\n=== detalhes do quadrado===");
        quadrado.imprimirDetalhes();
    }
}   