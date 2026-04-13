public class Estrada {

    public Hospital hospital;
    public Escola escola;
    public Ponte ponte;

    public Estrada(Hospital hospital, Escola escola, Ponte ponte) {
        this.hospital = hospital;
        this.escola = escola;
        this.ponte = ponte;
    }

    public void acessar() {
        System.out.println("Pessoa entrou na estrada");
        hospital.chegar();
    }
}
