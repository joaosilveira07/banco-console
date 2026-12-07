import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int op;
        do {
            System.out.println("==== Banco Digital de Console ====");
            System.out.println("1. Criar conta");
            System.out.println("2. Cadastrar Cliente");
            System.out.println("3. Transferir");
            System.out.println("4. Depositar");
            System.out.println("5. Sacar");
            System.out.println("6. Ver saldo");
            System.out.println("0. Sair");
            System.out.println("Digite sua opção: ");
            op = sc.nextInt();

            switch (op){
                case 1:
                    // to do
                    break;
                case 2:
                    // to do
                    break;
                case 3:
                    // to do
                    break;
                case 4:
                    // to do
                    break;
                case 5:
                    // to do
                    break;
                case 6:
                    // to do
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida, tente novamente!");
                    break;
            }
        } while (op != 0);
    }
}