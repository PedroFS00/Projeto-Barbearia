package Projeto_Inter;

public class Cliente extends Pessoa {

    private int idCliente;

    public Cliente() {
        super();
    }

    public Cliente(int idCliente, String nome, String email, String telefone) {
        super(nome, email, telefone);
        this.idCliente = idCliente;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("ID Cliente: " + idCliente);
    }
}