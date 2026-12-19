import java.io.Serializable;

public class Equipamento implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String patrimonio;
    private final String nome;
    private final String descricao;
    private final String categoria;
    private StatusEquipamento status;

    public Equipamento(String patrimonio, String nome, String descricao, String categoria) {
        if (patrimonio.isBlank() || nome.isBlank() || descricao.isBlank() || categoria.isBlank()) {
            throw new IllegalArgumentException("Preencha os dados do equipamento.");
        }

        this.patrimonio = patrimonio;
        this.nome = nome;
        this.descricao = descricao;
        this.categoria = categoria;
        this.status = StatusEquipamento.DISPONIVEL;
    }

    public String getPatrimonio() { return patrimonio; }
    public String getNome() { return nome; }
    public StatusEquipamento getStatus() { return status; }

    void alterarStatus(StatusEquipamento status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return patrimonio + " - " + nome + " - " + descricao + " - " + categoria + " - " + status;
    }
}
