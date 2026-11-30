public class Main {
    public static void main(String[] args) {
        Aluno a1 = new Aluno();
        Aluno a2 = new Aluno();
        Aluno a3 = new Aluno();

        a1.nome = "João";
        a1.idade = 20;
        a1.curso = "ADS";
        a1.matricula = 101;

        a2.nome = "Maria";
        a2.idade = 22;
        a2.curso = "Computação";
        a2.matricula = 102;

        a3.nome = "Pedro";
        a3.idade = 19;
        a3.curso = "Engenharia";
        a3.matricula = 103;

        a1.exibirDados();
        a2.exibirDados();
        a3.exibirDados();
    }
}
