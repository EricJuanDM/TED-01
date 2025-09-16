// Arquivo: Aluno.java

public class Aluno extends Usuario {
    public Aluno(String nome, String matricula) {
        super(nome, matricula);
    }
    @Override
    public int getPrazoDevolucaoEmDias() {
        return 15;
    }

    @Override
    public String toString() {
        return "Aluno [Nome: " + getNome() + ", Matrícula: " + getMatricula() + "]";
    }
}


