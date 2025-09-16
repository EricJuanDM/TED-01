
import java.util.Scanner; 

public class Main {

    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Sistema de Gerenciamento da Biblioteca ---");
            System.out.println("1. Cadastrar Livro");
            System.out.println("2. Cadastrar Usuario (Aluno/Professor)");
            System.out.println("3. Realizar Emprestimo");
            System.out.println("4. Realizar Devolucao");
            System.out.println("5. Listar Todos os Livros");
            System.out.println("6. Listar Emprestimos Ativos");
            System.out.println("7. Ver Historico de Emprestimos de um Usuario");
            System.out.println("0. Sair do Sistema");
            System.out.print("Escolha uma opcao: ");

            int opcao = scanner.nextInt(); 
            scanner.nextLine(); 
            switch (opcao) {
                case 1:
                    System.out.print("Digite o titulo do livro: ");
                    String titulo = scanner.nextLine();
                    System.out.print("Digite o autor do livro: ");
                    String autor = scanner.nextLine();
                    System.out.print("Digite o ano de publicacaoo: ");
                    int ano = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Digite o Número Padrão Internacional de Livro: ");
                    String isbn = scanner.nextLine();
                    System.out.print("Digite a quantidade disponivel: ");
                    int qtd = scanner.nextInt();
                    scanner.nextLine(); 

                    Livro novoLivro = new Livro(titulo, autor, ano, isbn, qtd);
                    biblioteca.cadastrarLivro(novoLivro);
                    break;
                case 2:
                    System.out.print("Digite o nome do usuário: ");
                    String nome = scanner.nextLine();
                    System.out.print("Digite a matrícula: ");
                    String matricula = scanner.nextLine();
                    System.out.print("Digite o tipo (1 para Aluno, 2 para Professor): ");
                    int tipo = scanner.nextInt();
                    scanner.nextLine();

                    if (tipo == 1) {
                        Aluno novoAluno = new Aluno(nome, matricula);
                        biblioteca.cadastrarUsuario(novoAluno);
                    } else if (tipo == 2) {
                        Professor novoProfessor = new Professor(nome, matricula);
                        biblioteca.cadastrarUsuario(novoProfessor);
                    } else {
                        System.out.println("Tipo de usuário inválido!");
                    }
                    break;
                case 3:
                    System.out.print("Digite o ISBN do livro para empréstimo: ");
                    String isbnEmprestimo = scanner.nextLine();
                    System.out.print("Digite a matrícula do usuário: ");
                    String matUsuarioEmprestimo = scanner.nextLine();
                    biblioteca.realizarEmprestimo(isbnEmprestimo, matUsuarioEmprestimo);
                    break;
                case 4:
                    System.out.print("Digite o ISBN do livro para devolução: ");
                    String isbnDevolucao = scanner.nextLine();
                    biblioteca.realizarDevolucao(isbnDevolucao);
                    break;
                case 5:
                    biblioteca.listarTodosOsLivros();
                    break;
                case 6:
                    biblioteca.listarEmprestimosAtivos();
                    break;
                case 7:
                    System.out.print("Digite a matrícula do usuário para ver o histórico: ");
                    String matHistorico = scanner.nextLine();
                    biblioteca.listarHistoricoUsuario(matHistorico);
                    break;
                case 0:
                    System.out.println("Saindo do sistema... Até logo!");
                    scanner.close();
                    return; 
                default:
                    System.out.println("Opção inválida! Por favor, tente novamente.");
                    break;
            }
        }
    }
}