import java.util.Scanner;

public class ContaTerminal{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite o número da conta: ");
        int numero = input.nextInt();

        System.out.println("Digite agencia da conta: ");
        String agencia = input.next();

        System.out.println("Por favor, digite seu nome: ");
        String nomeCliente = input.nextLine();
        input.nextLine();

        System.out.println("Digite seu saldo");
        Double saldo = input.nextDouble();

        System.out.println("Olá" + nomeCliente +", obrigado por criar uma conta em nosso banco, sua agência é "+ agencia + ", conta " + numero + " e seu saldo: R$"+saldo+ " já está disponível para saque.");

        input.close();
    }

}