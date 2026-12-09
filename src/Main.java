import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("SISTEMA CAMPUSLAB");

        System.out.print("Digite o nome do solicitante: ");
        String nome = scanner.nextLine();

        System.out.print("O solicitante está ativo? [1 - Sim] [2 - Não]: ");
        int ativo = scanner.nextInt();

        while (!(ativo == 1 || ativo == 2)) {
            System.out.println("**** Erro: Valores inválidos. ****");
            System.out.print("O solicitante está ativo? [1 - Sim] [2 - Não]: ");
            ativo = scanner.nextInt();
        }

        System.out.print("Quantos empréstimos possui: ");
        int emprestimos = scanner.nextInt();

        while (emprestimos < 0) {
            System.out.println("**** Erro: Quantidade de empréstimos inválida. ****");
            System.out.print("Quantos empréstimos possui: ");
            emprestimos = scanner.nextInt();
        }

        System.out.print("O solicitante possui empréstimo em atraso? [1 - Sim] [2 - Não]: ");
        int atraso = scanner.nextInt();

        while (!(atraso == 1 || atraso == 2)) {
            System.out.println("**** Erro: Valores inválidos. ****");
            System.out.print("O solicitante possui empréstimo em atraso? [1 - Sim] [2 - Não]: ");
            atraso = scanner.nextInt();
        }

        System.out.print("O equipamento está disponível? [1 - Sim] [2 - Não]: ");
        int disponivel = scanner.nextInt();

        while (!(disponivel == 1 || disponivel == 2)) {
            System.out.println("**** Erro: Valores inválidos.**** ");
            System.out.print("O equipamento está disponível? [1 - Sim] [2 - Não]: ");
            disponivel = scanner.nextInt();
        }

        System.out.println();
        System.out.println("==================================");
        System.out.println("     RESULTADO DA SOLICITAÇÃO     ");
        System.out.println("==================================");

        if (ativo == 1 && emprestimos < 2 && atraso == 2 && disponivel == 1){
            System.out.printf("Solicitação permitida para %s!", nome);
        } else {
            System.out.println("Solicitação não permitida.");

            if (ativo != 1) {
                System.out.println("Erro: O solicitante está inativo.");
            }

            if (emprestimos >= 2) {
                System.out.println("Erro: Já passou do limite de empréstimos.");
            }

            if (disponivel != 1) {
                System.out.println("Erro: equipamento indisponível.");
            }

            if (atraso == 1) {
                System.out.println("Erro: O solicitante possui empréstimo em atraso.");
            }
        }
    }
}