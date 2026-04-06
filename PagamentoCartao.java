package Projeto_Inter;

public class PagamentoCartao extends Pagamento {

    private String bandeira;

    public PagamentoCartao() {
        super();
    }

    public PagamentoCartao(double valor, String status, Agendamento agendamento, String bandeira) {
        super(valor, status, agendamento);
        this.bandeira = bandeira;
    }

    public String getBandeira() {
        return bandeira;
    }

    public void setBandeira(String bandeira) {
        this.bandeira = bandeira;
    }

    @Override
    public void processarPagamento() {
        double valorBase = getAgendamento().calcularValor();
        double taxa = valorBase * 0.03;
        double valorFinal = valorBase + taxa;

        setValor(valorFinal);
        setStatus("Pago");

        System.out.println("Pagamento com cartão: " + bandeira);
        System.out.printf("Valor base: R$ %.2f\n", valorBase);
        System.out.printf("Taxa (3%%): R$ %.2f\n", taxa);
        System.out.printf("Valor final: R$ %.2f\n", valorFinal);
    }
}
