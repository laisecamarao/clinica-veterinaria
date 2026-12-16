public class App {
    public static void main(String[] args) throws Exception {
        Clinica cl = new Clinica();
        
        Vacinacao v = new Vacinacao("678", "rafaela", 67);
        Consulta c = new Consulta("696", "banna", 86);
        Exame e = new Exame("689", "nick", 59, 41);

        cl.cadastrarAtendimento(e);
        cl.cadastrarAtendimento(c);
        cl.cadastrarAtendimento(v);

        System.out.println("=+= atendimentos atuais =+=");
        cl.exibirValorFinal();
        cl.calcularFaturamento();
        cl.excluirAtendimento("696");
        System.out.println("=+= atendimentos atuais =+=");
        cl.exibirValorFinal();

        cl.calcularFaturamento();

        cl.buscarAtendimento("678");
        
    }
}
