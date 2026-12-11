package atividade9;
public class Dispositivo {

    private String marca;
    private boolean ligado;

    public Dispositivo(String marca, boolean ligado) {
        this.marca = marca;
        this.ligado = ligado;
    }

    public String getMarca() {
        return marca;
    }

    public boolean isLigado() {
        return ligado;
    }

    protected void setLigado(boolean ligado) {
        this.ligado = ligado;
    }

    public void ligar() {
        setLigado(true);
        System.out.println(getMarca() + " ligado.");
    }

    public void desligar() {
        setLigado(false);
        System.out.println(getMarca() + " desligado.");
    }

    public void exibirEstado() {
        System.out.println("Marca: " + getMarca());
        System.out.println("Estado: " + (isLigado() ? "ligado" : "desligado"));
    }
}
