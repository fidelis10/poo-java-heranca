public class Funcionario {
    public String nome;
    public double salario;


    Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

  public double calcularBonus() {
       double bonus = salario * 0.05; 
        return bonus;
    }

    public void mostrarInfo() {
        System.out.println("Nome: " + nome);
        System.out.println("Salário: " + salario);
        System.out.println("Bônus: " + calcularBonus());
    }
}