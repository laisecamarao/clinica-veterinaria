import java.util.ArrayList;

public class Clinica {
    private ArrayList<Atendimento> atendimentos = new ArrayList<>();

    public void cadastrarAtendimento(Atendimento atendimento) {
        atendimentos.add(atendimento);
    }

    public Atendimento buscarAtendimento(String codigo) {
        for (int i = 0; i < atendimentos.size(); i++) {
            if (atendimentos.get(i).getCodigo()==codigo) {
                return atendimentos.get(i);
            }
        }
        return null;
    }

    public void excluirAtendimento(String codigo) {
        for (int i = 0; i < atendimentos.size(); i++) {
            if (atendimentos.get(i).getCodigo()==codigo) {
                atendimentos.remove(i);
                return;
            }
        }
    }

    public void exibirValorFinal() {
        for (int i = 0; i < atendimentos.size(); i++) {
            System.out.println("animal: " + atendimentos.get(i).getNomeAnimal());
            System.out.println("valor final: " + atendimentos.get(i).calcularValor());
            System.out.println("----------------------");
        }
    }

    public void calcularFaturamento() {
        double total = 0;
        for (int i = 0; i < atendimentos.size(); i++) {
            total = total + atendimentos.get(i).calcularValor();
        }
        System.out.println("faturamento total da clinica: " + total);
    }
}

    
