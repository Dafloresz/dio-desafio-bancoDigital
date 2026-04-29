package entities;

public abstract class Conta {
    private static int CONTADOR = 1;
    private final int agencia = 12;
    protected int numero;
    protected Cliente cliente;
    protected double saldo;

    public Conta(Cliente cliente) {
        this.numero = CONTADOR++;
        this.saldo = 0.0;
        this.cliente = cliente;
    }

    public int getAgencia() {
        return agencia;
    }

    public int getNumero() {
        return numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(Double amount) {
        saldo += amount;
    }

    public abstract void sacar(Double amount);

    public void transferir(Conta conta, Double amount, Transferencia transferencia) {
        sacar(amount + transferencia.getTaxa());
        conta.depositar(amount);
    }

    @Override
    public String toString() {
        return "Agência = " + agencia +
                ", Número:" + numero +
                ", Cliente: " + cliente +
                ", Saldo: " + saldo;
    }
}
