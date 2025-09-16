import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
       ArrayList<Funcionario> funcionarios = new ArrayList<Funcionario>(); 

       funcionarios.add(new Gerente("João", 5000, "Vendas")); 
       funcionarios.add(new Desenvolvedor("Maria", 3000, "Java")); 
       funcionarios.add(new Estagiario("Pedro", 1500, "Engenharia")); 

       for (Funcionario funcionario : funcionarios) { 
           funcionario.mostrarInfo(); 
       }
    }
}
