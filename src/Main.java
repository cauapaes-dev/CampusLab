import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {
        String arquivo = args.length == 0 ? "campuslab.dat" : args[0];
        try {
            CampusLab sistema = CampusLab.carregar(arquivo);
            while (true) {
                System.out.println("\n=== CAMPUSLAB ===");
                System.out.println("LAB001 - Responsável | ALU001 ou PRO001 - Solicitante | INA001 - Inativo");
                String matricula = ler("Matrícula (0 - sair): ");
                if (matricula.equals("0")) break;

                try {
                    Usuario usuario = sistema.buscarUsuario(matricula);
                    System.out.println("Olá, " + usuario.getNome() + " - " + usuario.getFuncao());

                    while (true) {
                        try {
                            if (usuario.isResponsavel()) {
                                System.out.println("\n1 - Cadastrar usuário\n2 - Consultar usuários\n3 - Cadastrar equipamento\n"
                                        + "4 - Consultar inventário\n5 - Analisar solicitação\n6 - Registrar retirada\n"
                                        + "7 - Registrar devolução\n8 - Manutenção\n9 - Histórico geral\n0 - Trocar usuário");
                            } else {
                                System.out.println("\n1 - Consultar equipamentos\n2 - Equipamentos disponíveis\n3 - Solicitar empréstimo\n"
                                        + "4 - Acompanhar solicitações\n5 - Cancelar solicitação\n6 - Histórico próprio\n0 - Trocar usuário");
                            }

                            int opcao = Integer.parseInt(ler("Opção: "));
                            if (opcao == 0) break;

                            boolean alterou;
                            if (usuario.isResponsavel()) {
                                alterou = menuResponsavel(sistema, usuario, opcao);
                            } else {
                                alterou = menuSolicitante(sistema, usuario, opcao);
                            }
                            if (alterou) {
                                sistema.salvar(arquivo);
                                System.out.println("Operação realizada com sucesso.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Erro: digite um número válido.");
                        } catch (IllegalArgumentException | IllegalStateException e) {
                            System.out.println("Erro: " + e.getMessage());
                        }
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println("Erro: " + e.getMessage());
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Erro ao acessar os dados: " + e.getMessage());
        } catch (java.util.NoSuchElementException e) {
            System.out.println("Entrada encerrada.");
        } finally {
            entrada.close();
        }
    }

    private static boolean menuSolicitante(CampusLab sistema, Usuario usuario, int opcao) {
        switch (opcao) {
            case 1:
                mostrar(sistema.listarEquipamentos(false));
                break;
            case 2:
                mostrar(sistema.listarEquipamentos(true));
                break;
            case 3:
                mostrar(sistema.listarEquipamentos(true));
                String patrimonio = ler("Patrimônio: ");
                if (!confirmar("Confirmar solicitação?")) return false;
                Emprestimo e = sistema.solicitar(usuario, patrimonio);
                System.out.println("Solicitação registrada com ID " + e.getId());
                return true;
            case 4:
                System.out.println("Solicitações e empréstimos em andamento:");
                for (Emprestimo emprestimo : sistema.listarEmprestimos(usuario, null)) {
                    if (emprestimo.ocupaVaga()) System.out.println(emprestimo);
                }
                break;
            case 5:
                mostrar(sistema.listarEmprestimos(usuario, StatusEmprestimo.AGUARDANDO_ANALISE));
                sistema.cancelar(usuario, id());
                return true;
            case 6:
                mostrar(sistema.listarEmprestimos(usuario, null));
                break;
            default:
                System.out.println("Opção inválida.");
        }
        return false;
    }

    private static boolean menuResponsavel(CampusLab sistema, Usuario usuario, int opcao) {
        switch (opcao) {
            case 1:
                String nome = ler("Nome: ");
                String matricula = ler("Matrícula: ");
                String email = ler("E-mail: ");
                boolean ativo = confirmar("Usuário ativo?");
                boolean responsavel = confirmar("É responsável pelo laboratório?");
                Usuario novo;
                if (responsavel) novo = new Responsavel(nome, matricula, email, ativo);
                else novo = new Solicitante(nome, matricula, email, ativo);
                sistema.cadastrarUsuario(usuario, novo);
                return true;
            case 2:
                mostrar(sistema.listarUsuarios(usuario));
                break;
            case 3:
                Equipamento equipamento = new Equipamento(ler("Patrimônio: "), ler("Nome: "),
                        ler("Descrição: "), ler("Categoria: "));
                sistema.cadastrarEquipamento(usuario, equipamento);
                return true;
            case 4:
                mostrar(sistema.listarEquipamentos(false));
                break;
            case 5:
                mostrar(sistema.listarEmprestimos(usuario, StatusEmprestimo.AGUARDANDO_ANALISE));
                int idAnalise = id();
                sistema.analisar(usuario, idAnalise, confirmar("Autorizar? (N rejeita)"));
                return true;
            case 6:
                mostrar(sistema.listarEmprestimos(usuario, StatusEmprestimo.AUTORIZADO));
                int idRetirada = id();
                if (!confirmar("Confirmar retirada?")) return false;
                sistema.retirar(usuario, idRetirada);
                System.out.println("Prazo de devolução: sete dias a partir de hoje.");
                return true;
            case 7:
                mostrar(sistema.listarEmprestimos(usuario, StatusEmprestimo.ATIVO));
                int idDevolucao = id();
                if (!confirmar("Confirmar devolução?")) return false;
                sistema.devolver(usuario, idDevolucao);
                return true;
            case 8:
                mostrar(sistema.listarEquipamentos(false));
                String patrimonio = ler("Patrimônio: ");
                sistema.manutencao(usuario, patrimonio, confirmar("Iniciar manutenção? (N encerra)"));
                return true;
            case 9:
                mostrar(sistema.listarEmprestimos(usuario, null));
                break;
            default:
                System.out.println("Opção inválida.");
        }
        return false;
    }

    private static String ler(String mensagem) {
        System.out.print(mensagem);
        return entrada.nextLine().trim();
    }

    private static int id() {
        int id = Integer.parseInt(ler("ID do empréstimo: "));
        if (id <= 0) throw new IllegalArgumentException("ID inválido.");
        return id;
    }

    private static boolean confirmar(String mensagem) {
        String resposta = ler(mensagem + " (S/N): ");
        if (resposta.equalsIgnoreCase("S")) return true;
        if (resposta.equalsIgnoreCase("N")) return false;
        throw new IllegalArgumentException("Digite S ou N.");
    }

    private static void mostrar(List<?> lista) {
        if (lista.isEmpty()) System.out.println("Nenhum registro encontrado.");
        for (Object item : lista) System.out.println(item);
    }
}
