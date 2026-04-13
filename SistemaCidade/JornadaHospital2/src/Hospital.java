public class Hospital {

    String nome;
    int capacidade;
    int medicos;

    public Hospital(String nome, int capacidade, int medicos) {
        this.nome = nome;
        this.capacidade = capacidade;
        this.medicos = medicos;
    }

    public void chegar() {
        System.out.println("Pessoa chegou ao hospital");
    }
}
