import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.println("Por favor digite o número da Agência:");
        String agencia = in.next();

        System.out.println("Por favor digite o número da conta:");
        int numero = in.nextInt();

        System.out.println("Por favor digite o nome do cliente:");
        String nomeCliente = in.next();

        double saldo = 0 ;

        ContaTerminal conta = new ContaTerminal(numero, agencia, nomeCliente, saldo);
        System.out.println(conta.gerarMensagemBoasVindas());

    }
}
