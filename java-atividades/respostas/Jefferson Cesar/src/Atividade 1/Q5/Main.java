public class Main {
    public static void main(String[] args) {
        Celular c1 = new Celular();
        Celular c2 = new Celular();

        c1.marca = "Samsung";
        c1.modelo = "A54";
        c1.bateria = 40;

        c2.marca = "Xiaomi";
        c2.modelo = "Redmi 10";
        c2.bateria = 60;

        c1.ligar();
        c1.carregarBateria();
        c1.exibirInformacoes();

        c2.ligar();
        c2.carregarBateria();
        c2.exibirInformacoes();
    }
}