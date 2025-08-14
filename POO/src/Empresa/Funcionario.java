public class Funcionario {
    public void calcularSalario() {
        double salario = 1518.00;
        double inss = 0.075;
        double desconto = salario*inss;
        System.out.println("valor líquido do salário do funcionário é, "+(salario-desconto));

    }
}
