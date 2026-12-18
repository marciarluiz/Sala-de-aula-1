// Classe para testar o sistema de formas geométricas
public class Main {
    public static void main(String[] args) {
        Circulo circulo = new Circulo(5.0);
        Retangulo retangulo = new Retangulo(4.0, 3.0);

        System.out.println("Círculo de raio " + circulo.getRaio());
        circulo.exibirResultado();

        System.out.println("Retângulo de base " + retangulo.getBase()
                + " e altura " + retangulo.getAltura());
        retangulo.exibirResultado();
    }
}
