import java.util.Scanner;
public class DoWhile1 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        String senha = "java123";
        String confirmar;

        do{
            System.err.println("digite sua senha:");
            confirmar = ler.nextLine();

        }while(senha.equals(confirmar));
        System.out.println("senha válida, você tem acesso ao sistema");
        ler.close();
    }
}
