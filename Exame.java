public class Exame extends Atendimento {
    private double custoLaboratorio;

    public Exame(String codigo, String nomeAnimal, double valorBase, double custoLaboratorio) {
        super(codigo, nomeAnimal, valorBase);
        this.custoLaboratorio = custoLaboratorio;
    }
    
    public double calcularValor() {
        return valorBase + custoLaboratorio;
    }
}
