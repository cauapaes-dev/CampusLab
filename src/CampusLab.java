import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CampusLab implements Serializable {
    private static final long serialVersionUID = 1L;
    private final ArrayList<Usuario> usuarios = new ArrayList<>();
    private final ArrayList<Equipamento> equipamentos = new ArrayList<>();
    private final ArrayList<Emprestimo> emprestimos = new ArrayList<>();
    private int proximoId = 1;

    public CampusLab() {
        // Dados fictícios para facilitar a demonstração.
        usuarios.add(new Responsavel("Responsável", "LAB001", "lab@exemplo.com", true));
        usuarios.add(new Solicitante("Aluno", "ALU001", "aluno@exemplo.com", true));
        usuarios.add(new Solicitante("Professor", "PRO001", "professor@exemplo.com", true));
        usuarios.add(new Solicitante("Aluno inativo", "INA001", "inativo@exemplo.com", false));
        equipamentos.add(new Equipamento("NB001", "Notebook", "Notebook Dell", "Informática"));
        equipamentos.add(new Equipamento("PJ001", "Projetor", "Projetor multimídia", "Audiovisual"));
        equipamentos.add(new Equipamento("CAM001", "Câmera", "Câmera digital", "Audiovisual"));
        equipamentos.add(new Equipamento("MIC001", "Microfone", "Microfone sem fio", "Áudio"));
    }

    public Usuario buscarUsuario(String matricula) {
        for (Usuario usuario : usuarios) {
            if (usuario.getMatricula().equalsIgnoreCase(matricula)) return usuario;
        }
        throw new IllegalArgumentException("Usuário não encontrado.");
    }

    private Equipamento buscarEquipamento(String patrimonio) {
        for (Equipamento equipamento : equipamentos) {
            if (equipamento.getPatrimonio().equalsIgnoreCase(patrimonio)) return equipamento;
        }
        throw new IllegalArgumentException("Equipamento não encontrado.");
    }

    private Emprestimo buscarEmprestimo(int id) {
        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getId() == id) return emprestimo;
        }
        throw new IllegalArgumentException("Empréstimo não encontrado.");
    }

    private void verificarResponsavel(Usuario ator) {
        if (!ator.isResponsavel() || !ator.isAtivo()) {
            throw new IllegalStateException("Operação exclusiva do responsável ativo.");
        }
    }

    public void cadastrarUsuario(Usuario ator, Usuario novo) {
        verificarResponsavel(ator);
        for (Usuario usuario : usuarios) {
            if (usuario.getMatricula().equalsIgnoreCase(novo.getMatricula())) {
                throw new IllegalArgumentException("Matrícula já cadastrada.");
            }
        }
        usuarios.add(novo);
    }

    public void cadastrarEquipamento(Usuario ator, Equipamento novo) {
        verificarResponsavel(ator);
        for (Equipamento equipamento : equipamentos) {
            if (equipamento.getPatrimonio().equalsIgnoreCase(novo.getPatrimonio())) {
                throw new IllegalArgumentException("Patrimônio já cadastrado.");
            }
        }
        equipamentos.add(novo);
    }

    public List<Usuario> listarUsuarios(Usuario ator) {
        verificarResponsavel(ator);
        return new ArrayList<>(usuarios);
    }

    public List<Equipamento> listarEquipamentos(boolean disponiveis) {
        ArrayList<Equipamento> lista = new ArrayList<>();
        for (Equipamento e : equipamentos) {
            if (!disponiveis || e.getStatus() == StatusEquipamento.DISPONIVEL) {
                lista.add(e);
            }
        }
        return lista;
    }

    public List<Emprestimo> listarEmprestimos(Usuario ator, StatusEmprestimo status) {
        if (ator.isResponsavel()) verificarResponsavel(ator);
        ArrayList<Emprestimo> lista = new ArrayList<>();

        for (Emprestimo e : emprestimos) {
            boolean permitido = ator.isResponsavel() || e.getSolicitante() == ator;
            if (permitido && (status == null || e.getStatus() == status)) lista.add(e);
        }
        return lista;
    }

    public Emprestimo solicitar(Usuario ator, String patrimonio) {
        if (!(ator instanceof Solicitante) || !ator.isAtivo()) {
            throw new IllegalStateException("Somente solicitantes ativos podem solicitar.");
        }

        int quantidade = 0;
        boolean atraso = false;
        for (Emprestimo e : emprestimos) {
            if (e.getSolicitante() == ator) {
                if (e.ocupaVaga()) quantidade++;
                if (e.estaAtrasado()) atraso = true;
            }
        }
        if (quantidade >= 2) throw new IllegalStateException("Limite de dois empréstimos atingido.");
        if (atraso) throw new IllegalStateException("Você possui empréstimo em atraso.");

        Equipamento equipamento = buscarEquipamento(patrimonio);
        if (equipamento.getStatus() != StatusEquipamento.DISPONIVEL) {
            throw new IllegalStateException("Equipamento indisponível.");
        }

        Emprestimo emprestimo = new Emprestimo(proximoId, (Solicitante) ator, equipamento, LocalDate.now());
        equipamento.alterarStatus(StatusEquipamento.RESERVADO);
        emprestimos.add(emprestimo);
        proximoId++;
        return emprestimo;
    }

    public void analisar(Usuario ator, int id, boolean autorizar) {
        verificarResponsavel(ator);
        Emprestimo e = buscarEmprestimo(id);
        if (autorizar) e.autorizar();
        else e.rejeitar();
    }

    public void cancelar(Usuario ator, int id) {
        Emprestimo e = buscarEmprestimo(id);
        if (e.getSolicitante() != ator) {
            throw new IllegalStateException("Você só pode cancelar suas próprias solicitações.");
        }
        e.cancelar();
    }

    public void retirar(Usuario ator, int id) {
        verificarResponsavel(ator);
        buscarEmprestimo(id).retirar(LocalDate.now());
    }

    public void devolver(Usuario ator, int id) {
        verificarResponsavel(ator);
        buscarEmprestimo(id).devolver(LocalDate.now());
    }

    public void manutencao(Usuario ator, String patrimonio, boolean iniciar) {
        verificarResponsavel(ator);
        Equipamento e = buscarEquipamento(patrimonio);
        if (iniciar) {
            if (e.getStatus() != StatusEquipamento.DISPONIVEL) {
                throw new IllegalStateException("Somente equipamento disponível pode entrar em manutenção.");
            }
            e.alterarStatus(StatusEquipamento.MANUTENCAO);
        } else {
            if (e.getStatus() != StatusEquipamento.MANUTENCAO) {
                throw new IllegalStateException("Equipamento não está em manutenção.");
            }
            e.alterarStatus(StatusEquipamento.DISPONIVEL);
        }
    }

    // Salva em um arquivo local. O arquivo temporário evita substituir os dados antes de concluir a gravação.
    public void salvar(String arquivo) throws IOException {
        Path destino = Path.of(arquivo).toAbsolutePath();
        Path temporario = Files.createTempFile(destino.getParent(), "campuslab-", ".tmp");
        try {
            try (ObjectOutputStream saida = new ObjectOutputStream(Files.newOutputStream(temporario))) {
                saida.writeObject(this);
            }
            Files.move(temporario, destino, StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temporario);
        }
    }

    public static CampusLab carregar(String arquivo) throws IOException, ClassNotFoundException {
        Path caminho = Path.of(arquivo);
        if (Files.notExists(caminho)) return new CampusLab();

        try (ObjectInputStream entrada = new ObjectInputStream(Files.newInputStream(caminho))) {
            // Permite somente os tipos de dados utilizados no programa.
            entrada.setObjectInputFilter(ObjectInputFilter.Config.createFilter(
                    "maxdepth=30;maxrefs=200000;maxbytes=30000000;java.base/*;CampusLab;Usuario;Solicitante;Responsavel;Equipamento;Emprestimo;StatusEquipamento;StatusEmprestimo;!*"));
            Object dados = entrada.readObject();
            if (!(dados instanceof CampusLab)) throw new IOException("Arquivo de dados inválido.");
            return (CampusLab) dados;
        }
    }
}
