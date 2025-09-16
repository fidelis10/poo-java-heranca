public class Principal {
    public static void main(String[] args) {
        System.out.println("Informações do Paciente: ");
        Pessoa paciente = new Paciente("1234", "Sulamerica", "Maria", 25, "1234567");
        paciente.imprimirInfo();
        
        System.out.println("Informações do Enfermeiro: ");
        Pessoa enfermeiro = new Enfermeiro(8, "Cirurgia", "12345", "Joao", 30, "9876543");
        enfermeiro.imprimirInfo();
    }
}
