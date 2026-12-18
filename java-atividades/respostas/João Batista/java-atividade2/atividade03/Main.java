// Atividade 3 - Sistema de Veículos (teste)
public class Main {

    public static void main(String[] args) {
        Carro carro1 = new Carro("Honda", "Civic", 2020, 4);
        Moto moto1 = new Moto("Yamaha", "Fazer", 2022, 250);

        carro1.exibirInformacoes();
        carro1.ligar();
        System.out.println();

        moto1.exibirInformacoes();
        moto1.ligar();
    }
}
