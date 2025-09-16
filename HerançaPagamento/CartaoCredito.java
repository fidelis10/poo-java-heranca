public class CartaoCredito extends SuperClasse {
    public String numeroCartao;

CartaoCredito(double valor, String numeroCartao) {
    super(valor);
    this.numeroCartao = numeroCartao;
}
    public void processarPagamento() {
        super.processarPagamento();
        System.out.println("Pagamento de R$ " + this.valor + " realizado com o cartão de crédito " + this.numeroCartao);
    }
}


