public class Boleto implements Pagamento{
    private String CPF;
    public Boleto(String cpf){
        this.CPF = cpf;
    }

    @Override
    public void processarPagamento(double valor) {
        System.out.println("**************************");
        System.out.printf("Processando pagamento via boleto bancário, CPF: %s%n",this.CPF);
        System.out.printf("Valor do pagamento R$ %.2f%n", valor);
        System.out.println("Pagamento processado.");
        System.out.println("**************************");
    }
}
