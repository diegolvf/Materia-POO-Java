import java.util.Scanner;
/**
 *
 * @author diego
 */
public class Aplic {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        int numConta, menu;
        double saldoConta, valor;
      
        System.out.print("Digite o número da Conta Corrente: ");
        numConta = entrada.nextInt();
        while (numConta < 1){
            System.out.print("Número de conta inválida, digite novamente: ");
            numConta = entrada.nextInt();
        } 
        System.out.print("Digite o saldo inicial da conta: ");
        saldoConta = entrada.nextDouble();
        while (saldoConta < 0){
            System.out.print("Saldo menor que 0, por favor digite novamente: ");
            saldoConta = entrada.nextDouble();
        }
        
        ContaCorrente objContaCorrente = new ContaCorrente(numConta, saldoConta);
        
        System.out.println("Conta criada com sucesso!");
        System.out.print("Número da conta: " + objContaCorrente.getNumero());
        System.out.println("Saldo inicial da conta: " + objContaCorrente.getSaldo());
        
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Mostrar número da conta");
            System.out.println("2 - Depositar dinheiro");
            System.out.println("3 - Sacar dinheiro");
            System.out.println("4 - Mostrar saldo atual");
            System.out.println("5 - Sair");
            System.out.print("Escolha: ");
            
            menu = entrada.nextInt();
        
            switch (menu) {

                case 1:
                    System.out.print("Número da conta: " + objContaCorrente.getNumero());
                    break;

                case 2:
                    System.out.print("Digite um valor para depositar: ");
                    valor = entrada.nextDouble();

                    while (valor < 1) {
                        System.out.print("Depósito inválido, por favor digite outro valor: ");
                        valor = entrada.nextDouble();
                    }
                    objContaCorrente.depositar(valor);
                    break;     

                case 3:
                    System.out.print("Digite um valor para sacar: ");
                    valor = entrada.nextDouble();

                    while (valor > objContaCorrente.getSaldo()) {
                        System.out.println("Saque inválido, por favor digite outro valor: ");
                        valor = entrada.nextDouble();
                    }
                    objContaCorrente.sacar(valor);
                    break;

                case 4:
                    System.out.print("Saldo Atual: " + objContaCorrente.getSaldo());
            }
        } while (menu!= 5);
        entrada.close();
    }
}
