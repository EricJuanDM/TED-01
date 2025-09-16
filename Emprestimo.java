import java.time.LocalDate;

public class Emprestimo {

    private Livro livro;
    private Usuario usuario;
    private LocalDate dataEmprestimo;
    private LocalDate dataPrevistaDevolucao;
    private LocalDate dataDevolucao; 

    public Emprestimo(Livro livro, Usuario usuario) {
        this.livro = livro;
        this.usuario = usuario;
        this.dataEmprestimo = LocalDate.now();
        this.dataDevolucao = null; 
        
        int prazo = usuario.getPrazoDevolucaoEmDias(); 
        this.dataPrevistaDevolucao = this.dataEmprestimo.plusDays(prazo);
    }

    public Livro getLivro() { return livro; }
    public Usuario getUsuario() { return usuario; }
    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public LocalDate getDataDevolucao() { return dataDevolucao; }
    public LocalDate getDataPrevistaDevolucao() { return dataPrevistaDevolucao; } 

    public void finalizar() {
        this.dataDevolucao = LocalDate.now();
    }

    @Override
    public String toString() {
        String devolucaoStr = (dataDevolucao == null) ? "Em andamento" : dataDevolucao.toString();
        return "Emprestimo [Livro: " + livro.getTitulo() + ", Usuário: " + usuario.getNome() + ", Empréstimo: " + dataEmprestimo + ", Prev. Devolução: " + dataPrevistaDevolucao + ", Devolvido em: " + devolucaoStr + "]";
    }
}