// Classe para testar o sistema de pagamentos
public class Main {
    public static void main(String[] args) {
        PagamentoPix pagamentoPix = new PagamentoPix(150.00, "joao@email.com");
        PagamentoCartao pagamentoCartao = new PagamentoCartao(600.00, 3);

        pagamentoPix.processarPagamento();
        pagamentoPix.exibirComprovante();

        System.out.println();

        pagamentoCartao.processarPagamento();
        pagamentoCartao.exibirComprovante();
    }
}
