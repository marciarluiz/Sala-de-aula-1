// Classe para testar o sistema de dispositivos eletrônicos
public class Main {
    public static void main(String[] args) {
        Televisao televisao = new Televisao("Samsung", 5);
        Computador computador = new Computador("Dell", "Windows");

        televisao.ligar();
        televisao.exibirEstado();
        televisao.desligar();
        televisao.exibirEstado();

        System.out.println();

        computador.ligar();
        computador.exibirEstado();
        computador.desligar();
        computador.exibirEstado();
    }
}
