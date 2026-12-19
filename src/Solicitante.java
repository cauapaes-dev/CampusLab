public class Solicitante extends Usuario {
    private static final long serialVersionUID = 1L;

    public Solicitante(String nome, String matricula, String email, boolean ativo) {
        super(nome, matricula, email, ativo);
    }

    @Override
    public String getFuncao() {
        return "Solicitante";
    }

    @Override
    public boolean isResponsavel() {
        return false;
    }
}
