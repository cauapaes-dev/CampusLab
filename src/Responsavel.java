public class Responsavel extends Usuario {
    private static final long serialVersionUID = 1L;

    public Responsavel(String nome, String matricula, String email, boolean ativo) {
        super(nome, matricula, email, ativo);
    }

    @Override
    public String getFuncao() {
        return "Responsável pelo laboratório";
    }

    @Override
    public boolean isResponsavel() {
        return true;
    }
}
