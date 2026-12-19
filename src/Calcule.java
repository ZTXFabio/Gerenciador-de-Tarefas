
import java.util.Scanner;
import java.util.ArrayList;

public class Calcule {
    public static void main(String[] args) {
        ArrayList<String> tarefas = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        int opcao = 0;

        while (opcao != 4) {

            System.out.println("=================== GERENCIADOR DE TAREFAS =====================");
            System.out.println("1- Adicionar Tarefa");
            System.out.println("2- Listar as Tarefas");
            System.out.println("3- Remova uma Tarefa");
            System.out.println("4- Sair");
            System.out.println("================================================================");
            System.out.println("Escolha uma opção");

            opcao = scanner.nextInt();

            if (opcao == 1) {
                scanner.nextLine();

                System.out.println("Escreva uma tarefa:");
                tarefas.add(scanner.nextLine());

            } else if (opcao == 2) {
                for (String tarefa : tarefas) {
                    System.out.println(tarefa);
                }

            } else if (opcao == 3) {
                // Remover tarefa

            } else if (opcao == 4) {
                System.out.println("Saindo do gerenciador...");

            } else {
                System.out.println("Opção inválida!");
            }
        }

        scanner.close();
    }
}
