public class Pix extends SuperClasse {
    public String chavePix;

    Pix (double valor, String chavePix) {
        super(valor);
        this.chavePix = chavePix;
    }

    public void processarPagamento() {
        super.processarPagamento();
        System.out.println("Pagamento de R$ " + this.valor + " realizado com a chave Pix " + this.chavePix);
    }
}
