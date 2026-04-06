package Projeto_Inter;

public class Servico {

    private int idServico;
    private String nome;
    private double preco;
    private int duracao;

    public Servico() {}

    public Servico(int idServico, String nome, double preco, int duracao) {
        this.idServico = idServico;
        this.nome = nome;
        this.preco = preco;
        this.duracao = duracao;
    }

    public int getIdServico() {
        return idServico;
    }

    public void setIdServico(int idServico) {
        this.idServico = idServico;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public void exibirInfo() {
        System.out.println("Serviço: " + nome);
        System.out.printf("Preço: R$ %.2f\n", preco);
        System.out.println("Duração: " + duracao + " min");
    }
}
