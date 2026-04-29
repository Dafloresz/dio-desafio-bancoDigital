package entities;

public class Corrente extends Conta{

    public Corrente(Cliente cliente) {
        super(cliente);
    }

    @Override
    public void sacar(Double amount) {
        if(super.getSaldo() >= amount){
           saldo -= amount;
        } else System.out.println("Saldo insuficiente!");
    }
}
