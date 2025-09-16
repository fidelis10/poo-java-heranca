public class Gerente extends Funcionario{
    public String departamento;
    public Gerente(String nome, double salario, String departamento) {
        super(nome, salario);
        this.departamento = departamento;
    }

    public double calcularBonus() {
        double bonus = salario * 0.2;
        return bonus;
    }

     public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Departamento: " + departamento);
     }
    

    
}
