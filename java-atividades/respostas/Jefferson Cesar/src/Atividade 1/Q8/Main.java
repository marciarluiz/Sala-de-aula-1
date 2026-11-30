public class Main {
    public static void main(String[] args) {
        Lampada l1 = new Lampada();
        Lampada l2 = new Lampada();

        l1.cor = "Branca";
        l1.potencia = 20;
        l1.ligar();

        l2.cor = "Amarela";
        l2.potencia = 15;
        l2.desligar();

        l1.mostrarEstado();
        l2.mostrarEstado();
    }
}