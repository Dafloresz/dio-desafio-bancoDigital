package entities;

public class Poupança extends Conta {
    private final double TAXA_ADMINISTRATIVA = 5.0;

    public Poupança(Cliente cliente) {
        super(cliente);
    }

    @Override
    public void sacar(Double amount) {
        if(super.getSaldo() >= amount){
            saldo -= (amount + TAXA_ADMINISTRATIVA);
        } else System.out.println("Saldo insuficiente!");
    }

}
