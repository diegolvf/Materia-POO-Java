/**
 *
 * @author diego
 */
public class ContaCorrente {
    private int numero;
    private double saldo;
    
    public ContaCorrente (int numConta, double saldoConta) {
        numero = numConta;
        saldo = saldoConta;  
    }
    
    public int getNumero () {
        return(numero);
    }
    
    public double getSaldo() {
        return(saldo);
    }
    
    public void depositar(double valor) {
        saldo += valor; // mesma coisa que saldo = saldo + valor
    }
    
    public void sacar(double valor) {
        saldo -= valor; // mesma coisa que saldo = saldo - valor
    }
}
