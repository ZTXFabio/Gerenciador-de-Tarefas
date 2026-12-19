import java.util.Scanner;
import java.util.ArrayList;
public class Calcule {
    public static void main(String[] args) {
        ArrayList<String> tarefas = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        System.out.println("=================== GERENCIADOR DE TAREFAS =====================");
        System.out.println("1- Adicionar Tarefa");
        System.out.println("2- Listar as Tarefas");
        System.out.println("3- Remova uma Tarefa");
        System.out.println("4- Sair");
        System.out.println("================================================================");
        System.out.println("Escolha uma opção");
        int opcao = scanner.nextInt();
        System.out.println("Escreva uma tarefa:");
        if (opcao == 1) {
            System.out.println("Tarefa Adicionada");
        } else if (opcao == 2) {
            System.out.println("Tarefas listadas com sucesso!");
        } else if (opcao == 3){
            System.out.println("Tarefa Removida");
        } else if (opcao == 4){
            System.out.println("Saindo...");
        }
    }
}