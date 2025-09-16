
public class Livro {
    private String titulo;
    private String autor;
    private int ano;
    private String isbn;
    private int quantidadeDisponivel;

    public Livro(String titulo, String autor, int ano, String isbn, int quantidadeDisponivel) {
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.isbn = isbn;
        this.quantidadeDisponivel = quantidadeDisponivel;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getQuantidadeDisponivel() {
        return quantidadeDisponivel;
    }

    public void setQuantidadeDisponivel(int quantidadeDisponivel) {
        this.quantidadeDisponivel = quantidadeDisponivel;
    }

    public void emprestar() {
        if (this.quantidadeDisponivel > 0) {
            this.quantidadeDisponivel--;
        }
    }

    public void devolver() {
        this.quantidadeDisponivel++;
    }
    
    @Override
    public String toString() {
        return "Livro [Título: " + titulo + ", Autor: " + autor + ", Ano: " + ano +
            ", ISBN: " + isbn + ", Disponível: " + quantidadeDisponivel + "]";
    }
}