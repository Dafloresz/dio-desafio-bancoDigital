package entities;

public enum Transferencia {
    DEBITO(0.60),
    CREDITO(3.0),
    TED(5.0),
    PIX(0.0);

    private final Double taxa;
    Transferencia(double taxa) {
        this.taxa = taxa;
    }

    public Double getTaxa() {
        return taxa;
    }
}
