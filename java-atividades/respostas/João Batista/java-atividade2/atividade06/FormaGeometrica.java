// Superclasse abstrata das formas geométricas
public abstract class FormaGeometrica {

    // Método abstrato: cada subclasse calcula a área do seu jeito
    public abstract double calcularArea();

    // Exibe a área calculada pela subclasse
    public void exibirResultado() {
        System.out.printf("Área calculada: %.2f%n", calcularArea());
    }
}
