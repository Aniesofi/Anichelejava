public class Gestor extends Funcionario{
    @Override
      public  void calcularSalario() {
        double salario = 8157.41;
        double inss = 0.14;
        double desconto = salario*inss;
        System.out.println("valor líquido do salário do gestor é, "+(salario-desconto));

    }
    
}
