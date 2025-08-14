public class ModeloCaneta {
   //caracteristica - atributo
   String cor;
   double ponta;
   int carga;
   boolean tampada;
   //comportamento - método
   public void tampar(){
    if(this.tampada == true){
        System.out.println("esso... caneta já está tampada.");
    }
    else {
        this.tampada = true;

    }
}
    public void destampar(){
        if(this.tampada == false){
            System.out.println("esso... caneta ja está destampada");
        }
        else {
            this.tampada = false;
        }
    }
    public void escrever(){
        if(this.tampada == true){
            System.out.println("esso... caneta tampada");
        }
        else {
            System.out.println("escrevendo");
            this.carga -=5;
        }
    }
    public void estado(){
         System.out.println("cor "+this.cor);
        System.out.println("ponta "+this.ponta);
        System.out.println("está tampada? "+this.tampada); 
        System.out.println("a carga está em "+this.carga+"%");

    }
    public static void main(String[] args) {
        ModeloCaneta caneta = new ModeloCaneta();
        caneta.cor = "vermelha";
        caneta.ponta = 0.7;
        caneta.carga = 100;
        caneta.tampada = false;

        //testando os métodos
        caneta.estado();
        caneta.escrever();
        caneta.tampar();
        caneta.escrever();
        caneta.destampar();
        caneta.estado();

    }

      

    }
   
   
    

