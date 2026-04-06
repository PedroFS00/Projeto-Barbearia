package Projeto_Inter;

public class Barbeiro extends Pessoa {

    private int idBarbeiro;
    private String especialidade;

    public Barbeiro() {
        super();
    }

    public Barbeiro(int idBarbeiro, String nome, String email, String telefone, String especialidade) {
        super(nome, email, telefone);
        this.idBarbeiro = idBarbeiro;
        this.especialidade = especialidade;
    }

    public int getIdBarbeiro() {
        return idBarbeiro;
    }

    public void setIdBarbeiro(int idBarbeiro) {
        this.idBarbeiro = idBarbeiro;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("ID do barbeiro: " + idBarbeiro);
        System.out.println("Especialidade: " + especialidade);
    }
}
