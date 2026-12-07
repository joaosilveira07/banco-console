import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int op;
        do {
            System.out.println("==== Banco Digital de Console ====");
            System.out.println("1. Criar conta");
            System.out.println("2. Depositar");
            System.out.println("3. Sacar");
            System.out.println("4. Ver saldo");
            System.out.println("0. Sair");
            System.out.println("Digite sua opção: ");
            op = sc.nextInt();

        } while (op != 0);
    }
}