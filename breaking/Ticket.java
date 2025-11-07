package breaking;

public class Ticket {

    int numero;
    double valor;
    boolean pago;

    public Ticket(int numero, double valor) {
        this.numero = numero;
        this.valor = valor;
        this.pago = false;
    }

    public int getNumero() {
        return numero;
    }

    public double getValor() {
        return valor;
    }

    public boolean isPago() {
        return pago;
    }

    public void marcarComoPago() {
        this.pago = true;
    }

    @Override
    public String toString() {
        return "Ticket Nº" + numero + " | valor: R$ " + valor + " | Pago " + (pago ? "Sim" : "Não");
    }
}

