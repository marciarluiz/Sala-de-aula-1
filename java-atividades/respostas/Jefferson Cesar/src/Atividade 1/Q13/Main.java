public class Main {
    public static void main(String[] args) {
        ArCondicionado ar = new ArCondicionado();

        ar.marca = "LG";
        ar.temperatura = 22;

        ar.ligar();

        ar.aumentarTemperatura();
        ar.aumentarTemperatura();

        ar.diminuirTemperatura();

        System.out.println("Marca: " + ar.marca);
        System.out.println("Temperatura: " + ar.temperatura + " graus");

        ar.desligar();
    }
}