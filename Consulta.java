public class Consulta extends Atendimento {

    public Consulta(String codigo, String nomeAnimal, double valorBase) {
        super(codigo, nomeAnimal, valorBase);
    }
    
    public double calcularValor() {
        return valorBase + 30;
    }
}
