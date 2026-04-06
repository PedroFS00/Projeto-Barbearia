package Projeto_Inter;

public class PagamentoDinheiro extends Pagamento {

    public PagamentoDinheiro() {
        super();
    }

    public PagamentoDinheiro(double valor, String status, Agendamento agendamento) {
        super(valor, status, agendamento);
    }

    @Override
    public void processarPagamento() {
        double valorBase = getAgendamento().calcularValor();

        setValor(valorBase);
        setStatus("Pago");

        System.out.println("Pagamento em dinheiro");
        System.out.printf("Valor: R$ %.2f\n", getValor());
    }
}
