public class Desenvolvedor extends Funcionario{
    public String linguagem;

    Desenvolvedor(String nome, double salario, String linguagem) {
        super(nome, salario);
        this.linguagem = linguagem;
    }

    public double calcularBonus() {
        double bonus = salario * 0.1;
        return bonus;
    }

    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Linguagem: " + linguagem);
    }
}
