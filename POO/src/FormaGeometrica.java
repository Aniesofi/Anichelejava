public abstract class FormaGeometrica {
    public String cor;
    public FormaGeometrica(String cor){
        this.cor = cor;
    }
    public abstract double calcularArea();
    public abstract double calcularPerimetro();
    public void imprimirDetalhes(){
        System.out.println("forma:"+this.getClass().getSimpleName());
        System.out.println("cor:"+cor);
        System.out.println("area:"+calcularArea());
        System.out.println("perimetro:"+calcularPerimetro());
    }
}