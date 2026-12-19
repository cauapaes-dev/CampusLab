import java.io.Serializable;
import java.time.LocalDate;

public class Emprestimo implements Serializable {
    private static final long serialVersionUID = 1L;
    private final int id;
    private final Solicitante solicitante;
    private final Equipamento equipamento;
    private final LocalDate dataSolicitacao;
    private LocalDate dataRetirada;
    private LocalDate prazoDevolucao;
    private LocalDate dataDevolucao;
    private StatusEmprestimo status;

    Emprestimo(int id, Solicitante solicitante, Equipamento equipamento, LocalDate data) {
        this.id = id;
        this.solicitante = solicitante;
        this.equipamento = equipamento;
        this.dataSolicitacao = data;
        this.status = StatusEmprestimo.AGUARDANDO_ANALISE;
    }

    public int getId() { return id; }
    public Solicitante getSolicitante() { return solicitante; }
    public Equipamento getEquipamento() { return equipamento; }
    public StatusEmprestimo getStatus() { return status; }

    public boolean ocupaVaga() {
        return status == StatusEmprestimo.AGUARDANDO_ANALISE
                || status == StatusEmprestimo.AUTORIZADO || status == StatusEmprestimo.ATIVO;
    }

    public boolean estaAtrasado() {
        return status == StatusEmprestimo.ATIVO && LocalDate.now().isAfter(prazoDevolucao);
    }

    void autorizar() {
        if (status != StatusEmprestimo.AGUARDANDO_ANALISE) {
            throw new IllegalStateException("Solicitação já analisada ou cancelada.");
        }
        status = StatusEmprestimo.AUTORIZADO;
    }

    void rejeitar() {
        if (status != StatusEmprestimo.AGUARDANDO_ANALISE) {
            throw new IllegalStateException("Solicitação já analisada ou cancelada.");
        }
        status = StatusEmprestimo.REJEITADO;
        equipamento.alterarStatus(StatusEquipamento.DISPONIVEL);
    }

    void cancelar() {
        if (status != StatusEmprestimo.AGUARDANDO_ANALISE) {
            throw new IllegalStateException("Só é possível cancelar antes da análise.");
        }
        status = StatusEmprestimo.CANCELADO;
        equipamento.alterarStatus(StatusEquipamento.DISPONIVEL);
    }

    void retirar(LocalDate data) {
        if (status != StatusEmprestimo.AUTORIZADO) {
            throw new IllegalStateException("A retirada precisa de autorização.");
        }
        if (data.isBefore(dataSolicitacao)) {
            throw new IllegalArgumentException("Data de retirada inválida.");
        }
        dataRetirada = data;
        prazoDevolucao = data.plusDays(7);
        status = StatusEmprestimo.ATIVO;
        equipamento.alterarStatus(StatusEquipamento.EMPRESTADO);
    }

    void devolver(LocalDate data) {
        if (status != StatusEmprestimo.ATIVO) {
            throw new IllegalStateException("O empréstimo não está ativo.");
        }
        if (data.isBefore(dataRetirada)) {
            throw new IllegalArgumentException("Data de devolução inválida.");
        }
        dataDevolucao = data;
        status = StatusEmprestimo.FINALIZADO;
        equipamento.alterarStatus(StatusEquipamento.DISPONIVEL);
    }

    @Override
    public String toString() {
        return id + " - " + solicitante.getNome() + " (" + solicitante.getMatricula() + ") - "
                + equipamento.getNome() + " (" + equipamento.getPatrimonio() + ") - " + status
                + " | Solicitação: " + dataSolicitacao
                + " | Retirada: " + (dataRetirada == null ? "-" : dataRetirada)
                + " | Prazo: " + (prazoDevolucao == null ? "-" : prazoDevolucao)
                + " | Devolução: " + (dataDevolucao == null ? "-" : dataDevolucao)
                + (estaAtrasado() ? " | ATRASADO" : "");
    }
}
