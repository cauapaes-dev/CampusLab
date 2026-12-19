import java.io.Serializable;

public abstract class Usuario implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String nome;
    private final String matricula;
    private final String email;
    private final boolean ativo;

    protected Usuario(String nome, String matricula, String email, boolean ativo) {
        if (nome.isBlank() || matricula.isBlank() || email.isBlank() || !email.contains("@")) {
            throw new IllegalArgumentException("Dados do usuário inválidos.");
        }
        this.nome = nome;
        this.matricula = matricula;
        this.email = email;
        this.ativo = ativo;
    }

    public String getNome() { return nome; }
    public String getMatricula() { return matricula; }
    public boolean isAtivo() { return ativo; }

    public abstract String getFuncao();
    public abstract boolean isResponsavel();

    @Override
    public String toString() {
        return matricula + " - " + nome + " - " + email + " - " + getFuncao()
                + " - " + (ativo ? "Ativo" : "Inativo");
    }
}
