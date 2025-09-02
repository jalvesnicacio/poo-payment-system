//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.List;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        List<Pagamento> pagamentos = new ArrayList<>();
        pagamentos.add(new CartaoCredito("1234-5678-9876-5432"));
        pagamentos.add(new Boleto("001.002.003-4"));
        pagamentos.add(new Pix("usuario@banco.com"));
        pagamentos.add(new Debito("1234-8"));
        double valor = 250.00;

        for(Pagamento pag : pagamentos){
            pag.processarPagamento(valor);
        }
    }
}
