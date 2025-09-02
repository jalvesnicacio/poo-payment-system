public class Pix implements Pagamento{
    private String chavePix;

    public Pix(String chave){
        this.chavePix = chave;
    }
    @Override
    public void processarPagamento(double valor) {
        System.out.println("**************************");
        System.out.printf("Processando pagamento via Pix, chave: %s%n",this.chavePix);
        System.out.printf("Valor do pagamento R$ %.2f%n", valor);
        System.out.println("Pagamento processado.");
        System.out.println("**************************");
    }
}
