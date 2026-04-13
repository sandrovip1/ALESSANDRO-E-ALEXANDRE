public class Main {

    public static void main(String[] args) {
        Hospital hospital = new Hospital("Hospital Central", 200, 50);
        Escola escola = new Escola("Escola Estadual", 300, 20);
        Ponte ponte = new Ponte("Suspensa", 150, 1);
        Estrada estrada = new Estrada(hospital, escola, ponte);
        Casa casa = new Casa("Rua das Flores, 10", 3, 4);
        Pessoa pessoa = new Pessoa();
        pessoa.irAoHospital(casa, estrada);
    }
}
