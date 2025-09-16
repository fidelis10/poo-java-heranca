public class Paciente extends Pessoa {

    String matricula;
    String planoDeSaude;


Paciente(String matricula, String planoDeSaude, String nome, int idade, String documento)
{
    super(nome, idade, documento); // Chama o construtor da superclasse
    this.matricula = matricula;
    this.planoDeSaude = planoDeSaude;
}

public void imprimirInfo() {
    super.imprimirInfo(); // Chama o método imprimirInfo da superclasse
    System.out.println("Matricula: " + this.matricula);
    System.out.println("Plano de Saude: " + this.planoDeSaude);
}
}