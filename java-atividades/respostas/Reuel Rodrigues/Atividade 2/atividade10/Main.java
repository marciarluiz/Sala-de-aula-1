public class Main {
    public static void main(String[] args) {
        Onibus onibus1 = new Onibus("Mercedes", 40, 5.0);
        Onibus onibus2 = new Onibus("Volvo", 50, 5.5);
        Bicicleta bicicleta1 = new Bicicleta("Caloi", 1, "Urbana");
        Bicicleta bicicleta2 = new Bicicleta("Monark", 1, "Passeio");

        onibus1.mover();
        onibus1.exibirInformacoes();
        System.out.println();
        onibus2.mover();
        onibus2.exibirInformacoes();
        System.out.println();
        bicicleta1.mover();
        bicicleta1.exibirInformacoes();
        System.out.println();
        bicicleta2.mover();
        bicicleta2.exibirInformacoes();
        System.out.println();
    }
}
