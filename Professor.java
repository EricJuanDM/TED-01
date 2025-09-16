public class Professor extends Usuario {
    public Professor(String nome, String matricula) {
        super(nome, matricula);
    }

    @Override
    public int getPrazoDevolucaoEmDias() {
        return 30;
    }
    
    @Override
    public String toString() {
        return "Professor [Nome: " + getNome() + ", Matrícula: " + getMatricula() + "]";
    }
}
