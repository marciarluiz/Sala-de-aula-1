//polimorfismo permite que utilizemos o mesmo método (apresentar()), mas obtenhamos resultados diferentes dependendo do objeto.
//O @Override é uma anotação utilizada no Java para indicar que estamos sobrescrevendo um método que já existe na classe mãe.
//extends ele permite que uma classe receba características e funcionalidades de outra classe.
public class Aluno extends Pessoa {

    @Override

    public void apresentar() {

        System.out.println("Eu sou um aluno");

    }

}
