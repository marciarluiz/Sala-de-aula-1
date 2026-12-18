// Subclasse que representa um círculo
public class Circulo extends FormaGeometrica {
    private double raio;

    public Circulo(double raio) {
        super();
        this.raio = raio;
    }

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    // Área do círculo: pi * raio ao quadrado
    @Override
    public double calcularArea() {
        return Math.PI * raio * raio;
    }
}
