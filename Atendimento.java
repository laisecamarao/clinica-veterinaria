public abstract class Atendimento {
    protected String codigo;
    protected String nomeAnimal;
    protected double valorBase;

    public String getCodigo() {
        return codigo;
    }

    public String getNomeAnimal() {
        return nomeAnimal;
    }

    public double getValorBase() {
        return valorBase;
    }

    public Atendimento(String codigo, String nomeAnimal, double valorBase) {
        this.codigo = codigo;
        this.nomeAnimal = nomeAnimal;
        this.valorBase = valorBase;
    }

    public abstract double calcularValor();
}
