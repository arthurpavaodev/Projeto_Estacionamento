package breaking;

import java.util.ArrayList;

public class Estacionamento {
    ArrayList<Ticket> tickets;
    double valorFixo;
    double saldoTotal;
    int proximoNumero;

    public Estacionamento(double valorFixo){
        this.tickets = new ArrayList<>();
        this.valorFixo = valorFixo;
        this.saldoTotal = 0.0;
        this.proximoNumero = 1;
    }

    public void emitirTicket(){
        Ticket novoTicket = new Ticket(proximoNumero, valorFixo);
        tickets.add(novoTicket);
        System.out.println("Ticket emitido com sucesso: " + novoTicket);
        proximoNumero++;
    }

    public void pagarTicket(int numero){
        for (Ticket t : tickets){
            if (t.getNumero() == numero){
                if (!t.isPago()){
                    t.marcarComoPago();
                    saldoTotal += t.getValor();
                    System.out.println("Ticket " + numero + " pago com sucesso!");
                    return;
                }else{
                    System.out.println("Ticket já foi pago antes!");
                    return;
                }
            }
        }
        System.out.println("Ticket não encontrado!");
    }

    public void consultarSaldo(){
        System.out.println("Saldo total: R$ " + saldoTotal);
    }

    public void listarTicket(){
        if (tickets.isEmpty()){
            System.out.println("Nenhum ticket emitido ainda.");
        }else{
            System.out.println("=== Lista de Tickets ===");
            for (Ticket t : tickets){
                System.out.println(t);
            }
        }
    }
}
