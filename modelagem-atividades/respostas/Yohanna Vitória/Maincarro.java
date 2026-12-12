public class Main {

    public static void main(String[] args) {

        Carro carro = new Carro("Civic", 2022);

        System.out.println(carro.getModelo());

        carro.ligar();
    }
}