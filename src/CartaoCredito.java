public class CartaoCredito implements Pagamento{
    private String numCartao;

    public CartaoCredito(String numCartao){
        this.numCartao = numCartao;
    }

    @Override
    public void processarPagamento(double valor) {
        System.out.println("**************************");
        System.out.printf("Conectando à operadora do cartão %s%n",numCartao);
        System.out.printf("Solicitando pagamento para a transação (valor R$ %.2f)%n", valor);
        System.out.println("Pagamento autorizado.");
        System.out.println("**************************");
    }
}
