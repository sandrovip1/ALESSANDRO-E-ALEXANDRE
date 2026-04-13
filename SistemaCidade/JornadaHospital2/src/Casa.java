public class Casa {

    String endereco;
    int quartos;
    int moradores;

    public Casa(String endereco, int quartos, int moradores) {
        this.endereco = endereco;
        this.quartos = quartos;
        this.moradores = moradores;
    }

    public void sair() {
        System.out.println("Pessoa saiu de casa");
    }
}
