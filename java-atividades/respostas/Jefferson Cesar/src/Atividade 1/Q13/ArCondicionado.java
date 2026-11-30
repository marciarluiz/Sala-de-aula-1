public class ArCondicionado {
    String marca;
    int temperatura;
    boolean ligado;

    void ligar() {
        ligado = true;
        System.out.println("Ar condicionado ligado!");
    }

    void desligar() {
        ligado = false;
        System.out.println("Ar condicionado desligado!");
    }

    void aumentarTemperatura() {
        if (temperatura < 30) {
            temperatura++;
        }
    }

    void diminuirTemperatura() {
        if (temperatura > 16) {
            temperatura--;
        }
    }
}
