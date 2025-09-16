class SuperClasse {
    public double valor;


   SuperClasse(double valor) {
        this.valor = valor;
    }
    
    public void processarPagamento() {
       System.out.println("Pagamento de R$ " + this.valor + " realizado");
    }

    public void mostrarRecibo() {
        System.out.println("O valor do recibo é: " + this.valor);
    }

}