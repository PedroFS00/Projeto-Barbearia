package Projeto_Inter;

public class Pagamento {

    private double valor;
    private String status;
    private Agendamento agendamento;

    public Pagamento() {}

    public Pagamento(double valor, String status, Agendamento agendamento) {
        this.valor = valor;
        this.status = status;
        this.agendamento = agendamento;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Agendamento getAgendamento() {
        return agendamento;
    }

    public void setAgendamento(Agendamento agendamento) {
        this.agendamento = agendamento;
    }

    public void processarPagamento() {
        valor = agendamento.calcularValor();
        status = "Pago";

        System.out.println("Pagamento realizado com sucesso!");
        System.out.printf("Valor pago: R$ %.2f\n", valor);
    }
}
