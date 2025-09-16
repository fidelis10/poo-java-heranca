import java.util.ArrayList;

public class Main {
    ArrayList<SuperClasse> pagamentos = new ArrayList<SuperClasse>();
    
    public static void main(String[] args) {
        Main main = new Main();
        main.pagamentos.add(new Boleto(100, "1234567890"));
        main.pagamentos.add(new CartaoCredito(200, "1234-5678-9012-3456"));
        main.pagamentos.add(new Pix(300, "1234567890"));
        
        for (SuperClasse pagamento : main.pagamentos) {
            pagamento.processarPagamento();
            pagamento.mostrarRecibo();
        }
    }

}
