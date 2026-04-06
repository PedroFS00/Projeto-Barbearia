package Projeto_Inter;

public class Agendamento {

    private String data;
    private String hora;
    private String status;
    private Cliente cliente;
    private Barbeiro barbeiro;
    private Servico servico;

    public Agendamento() {}

    public Agendamento(String data, String hora, String status,
                       Cliente cliente, Barbeiro barbeiro, Servico servico) {
        this.data = data;
        this.hora = hora;
        this.status = status;
        this.cliente = cliente;
        this.barbeiro = barbeiro;
        this.servico = servico;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double calcularValor() {
        return servico.getPreco();
    }

    public void exibirInfo() {
        System.out.println("Data: " + data);
        System.out.println("Hora: " + hora);
        System.out.println("Status: " + status);
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Barbeiro: " + barbeiro.getNome());
        System.out.println("Serviço: " + servico.getNome());
        System.out.printf("Valor: R$ %.2f\n", servico.getPreco());
    }
}