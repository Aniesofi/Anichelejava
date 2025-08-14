public class Encarregado  extends Funcionario{
    @Override 
    public  void calcularSalario() {
        double salario = 2793.88;
        double inss = 0.09;
        double desconto = salario*inss;
        System.out.println("valor líquido do salário do encarregado é, "+(salario-desconto));

    }
}
