public class Estagiario extends Funcionario{
    public String universidade;

    Estagiario(String nome, double salario, String universidade) {
        super(nome, salario);
        this.universidade = universidade;
    }

    public double calcularBonus() {
        double bonus = 500;
        return bonus;
    }

    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Universidade: " + universidade);
    }
}
