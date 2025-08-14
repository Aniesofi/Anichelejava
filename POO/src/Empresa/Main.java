public class Main {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario();
        Encarregado encarregado = new Encarregado();
        Gerente gerente = new Gerente();
        Gestor gestor = new Gestor();

        funcionario.calcularSalario();
        encarregado.calcularSalario();
        gerente.calcularSalario();
        gestor.calcularSalario();




    }

}