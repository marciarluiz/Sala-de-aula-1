public class Main{
    public static void main(String[] args) {
        Carro c1 = new Carro();
        Carro c2 = new Carro();

        c1.modelo = "Civic";
        c1.marca = "Honda";
        c1.ano = 2020;

        c2.modelo = "Corolla";
        c2.marca = "Toyota";
        c2.ano = 2022;

        c1.ligar();
        c1.ligar();
        c1.exibirInformacoes();
        c1.desligar();

        c2.ligar();
        c2.exibirInformacoes();
    }
}
