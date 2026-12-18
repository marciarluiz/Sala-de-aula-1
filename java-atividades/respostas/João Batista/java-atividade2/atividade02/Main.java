// Atividade 2 - Sistema de Animais (teste)
public class Main {

    public static void main(String[] args) {
        Cachorro cachorro1 = new Cachorro("Rex", 4, "Labrador");
        Gato gato1 = new Gato("Mimi", 2, "Branco");

        cachorro1.exibirDados();
        cachorro1.emitirSom();
        System.out.println();

        gato1.exibirDados();
        gato1.emitirSom();
    }
}
