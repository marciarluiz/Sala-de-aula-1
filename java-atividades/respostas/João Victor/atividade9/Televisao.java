package atividade9;
public class Televisao extends Dispositivo {

    private int canal;

    public Televisao(String marca, boolean ligado, int canal) {
        super(marca, ligado);
        this.canal = canal;
    }

    public int getCanal() {
        return canal;
    }

    @Override
    public void ligar() {
        setLigado(true);
        System.out.println("Televisão ligada no canal informado");
    }

    @Override
    public void exibirEstado() {
        System.out.println("Tipo: Televisão");
        super.exibirEstado();
        System.out.println("Canal: " + getCanal());
    }
}
