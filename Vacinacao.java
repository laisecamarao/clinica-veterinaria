public class Vacinacao extends Atendimento{

    public Vacinacao(String codigo, String nomeAnimal, double valorBase) {
        super(codigo, nomeAnimal, valorBase);
    }
    
    public double calcularValor() {
        return valorBase * 1.15;
    }
}
