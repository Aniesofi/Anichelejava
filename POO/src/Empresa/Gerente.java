public class Gerente extends Funcionario{
    @Override  
    public  void calcularSalario() {
        double salario = 4190.84;
        double inss = .012;
        double desconto = salario*inss;
        System.out.println("valor líquido do salário do gerente é, "+(salario-desconto));

    }
}
