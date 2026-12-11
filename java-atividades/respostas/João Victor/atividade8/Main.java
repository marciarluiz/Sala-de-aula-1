package atividade8;
public class Main {
    public static void main(String[] args) {
        PagamentoPix pix = new PagamentoPix(350.00, "joao@email.com");
        PagamentoCartao cartao = new PagamentoCartao(1600.00, 4);

        pix.processarPagamento();
        pix.exibirComprovante();
        System.out.println();
        cartao.processarPagamento();
        cartao.exibirComprovante();
    }
}
