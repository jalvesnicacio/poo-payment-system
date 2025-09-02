public class Debito implements Pagamento {
    private String numConta;
    public Debito(String s) {
        this.numConta = s;
    }

    @Override
    public void processarPagamento(double valor) {
        System.out.println("**************************");
        System.out.printf("Processando pagamento via débito bancário, Conta: %s%n",this.numConta);
        System.out.printf("Valor do pagamento R$ %.2f%n", valor);
        System.out.println("Pagamento processado.");
        System.out.println("**************************");
    }
}
