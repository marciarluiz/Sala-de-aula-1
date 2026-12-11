package atividade2;

public class Main {

    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro("Princesa", 3, "Labrador");
        Gato gato = new Gato("Bel", 2, "Laranja");

        System.out.println("=== Cachorro ===");
        cachorro.exibirDados();
        cachorro.emitirSom();

        System.out.println();

        System.out.println("=== Gato ===");
        gato.exibirDados();
        gato.emitirSom();
    }
}