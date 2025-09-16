
import java.util.ArrayList;
import java.util.List;


public class Biblioteca {

    private List<Livro> livros;
    private List<Usuario> usuarios;
    private List<Emprestimo> emprestimos;

    public Biblioteca() {
        this.livros = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.emprestimos = new ArrayList<>();
    }

    public void cadastrarLivro(Livro livro) {
        this.livros.add(livro);
        System.out.println("Livro '" + livro.getTitulo() + "' cadastrado com sucesso!");
    }

    public void cadastrarUsuario(Usuario usuario) {
        this.usuarios.add(usuario);
        System.out.println("Usuário '" + usuario.getNome() + "' cadastrado com sucesso!");
    }
    
    
    public Livro buscarLivroPorIsbn(String isbn) {
        for (Livro livro : this.livros) {
            if (livro.getIsbn().equals(isbn)) {
                return livro; 
            }
        }
        return null; 
    }

    
    public Usuario buscarUsuarioPorMatricula(String matricula) {
        for (Usuario usuario : this.usuarios) {
            if (usuario.getMatricula().equals(matricula)) {
                return usuario;
            }
        }
        return null;
    }

    public void listarTodosOsLivros() {
        System.out.println("\n--- Lista de Todos os Livros ---");
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }
        for (Livro livro : this.livros) {
            System.out.println(livro.toString());
        }
        System.out.println("---------------------------------");
    }
    
    public void realizarEmprestimo(String isbn, String matricula) {
        Livro livro = buscarLivroPorIsbn(isbn);
        Usuario usuario = buscarUsuarioPorMatricula(matricula);

        // 1. Validações
        if (livro == null) {
            System.out.println("Erro: Livro com ISBN " + isbn + " não encontrado.");
            return;
        }
        if (usuario == null) {
            System.out.println("Erro: Usuário com matrícula " + matricula + " não encontrado.");
            return;
        }
        if (livro.getQuantidadeDisponivel() == 0) {
            System.out.println("Erro: Livro '" + livro.getTitulo() + "' não está disponível no momento.");
            return;
        }

        livro.emprestar(); 
        Emprestimo novoEmprestimo = new Emprestimo(livro, usuario);
        this.emprestimos.add(novoEmprestimo);

        System.out.println("Empréstimo realizado com sucesso!");
        System.out.println(novoEmprestimo.toString());
    }

    public void realizarDevolucao(String isbn) {
        Emprestimo emprestimoADevolver = null;
        
        for (Emprestimo emp : this.emprestimos) {
            if (emp.getLivro().getIsbn().equals(isbn) && emp.getDataDevolucao() == null) {
                emprestimoADevolver = emp;
                break; }
        }

    
        if (emprestimoADevolver == null) {
            System.out.println("Erro: Nenhum empréstimo ativo encontrado para o livro com ISBN " + isbn);
            return;
        }

        emprestimoADevolver.getLivro().devolver(); 
        emprestimoADevolver.finalizar(); 

        System.out.println("Devolução do livro '" + emprestimoADevolver.getLivro().getTitulo() + "' realizada com sucesso!");
    }
    // ... (dentro da classe Biblioteca, após os outros métodos)

    // --- MÉTODOS NOVOS PARA RELATÓRIOS ---

    /**
     * Lista todos os empréstimos que ainda não foram devolvidos.
     * 
     */
    public void listarEmprestimosAtivos() {
        System.out.println("\n--- Lista de Empréstimos Ativos ---");
        boolean encontrouAtivos = false;
        for (Emprestimo emp : this.emprestimos) {
            if (emp.getDataDevolucao() == null) {
                System.out.println(emp.toString());
                encontrouAtivos = true;
            }
        }
        if (!encontrouAtivos) {
            System.out.println("Nenhum empréstimo ativo no momento.");
        }
        System.out.println("------------------------------------");
    }

    public void listarHistoricoUsuario(String matricula) {
        Usuario usuario = buscarUsuarioPorMatricula(matricula);
        if (usuario == null) {
            System.out.println("Erro: Usuário com matrícula " + matricula + " não encontrado.");
            return;
        }

        System.out.println("\n--- Histórico de Empréstimos para: " + usuario.getNome() + " ---");
        boolean encontrouEmprestimos = false;
        for (Emprestimo emp : this.emprestimos) {
            if (emp.getUsuario().getMatricula().equals(matricula)) {
                System.out.println(emp.toString());
                encontrouEmprestimos = true;
            }
        }
        if (!encontrouEmprestimos) {
            System.out.println("Nenhum empréstimo encontrado para este usuário.");
        }
        System.out.println("-----------------------------------------------------");
    }

}

    
