public class Main {
    public static void main(String[] args) {
        TV tv = new TV
        ();

        tv.marca = "Samsung";
        tv.volume = 50;
        tv.canal = 10;

        tv.aumentarVolume();
        tv.aumentarVolume();
        tv.diminuirVolume();
        tv.mudarCanal(20);

        System.out.println("Marca: " + tv.marca);
        System.out.println("Volume: " + tv.volume);
        System.out.println("Canal: " + tv.canal);
    }
}