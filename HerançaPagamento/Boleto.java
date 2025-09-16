public class Boleto extends SuperClasse{
    public String codigoBarras;

  Boleto(double valor, String codigoBarras) {
    super(valor);
    this.codigoBarras = codigoBarras;
  }

  public void processarPagamento() {
    super.processarPagamento();
    System.out.println("Pagamento de R$ " + this.valor + " realizado com o código de barras " + this.codigoBarras);
  }

}
