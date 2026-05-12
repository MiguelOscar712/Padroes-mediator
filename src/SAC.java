package padroescomportamentais.mediator;

public class SAC {

    private static SAC instancia = new SAC();

    private SAC() {}

    public static SAC getInstancia() {
        return instancia;
    }

    public String receberElogioFarmaceutico(String mensagem) {
        return "O SAC da Farmácia agradece seu contato.\n" +
                "O Farmacêutico respondeu sua demanda conforme mensagem a seguir.\n" +
                ">>" + Farmaceutico.getInstancia().receberElogio(mensagem);
    }

    public String receberReclamacaoFarmaceutico(String mensagem) {
        return "O SAC da Farmácia agradece seu contato.\n" +
                "O Farmacêutico respondeu sua demanda conforme mensagem a seguir.\n" +
                ">>" + Farmaceutico.getInstancia().receberReclamacao(mensagem);
    }

    public String receberDuvidaFarmaceutico(String mensagem) {
        return "O SAC da Farmácia agradece seu contato.\n" +
                "O Farmacêutico respondeu sua demanda conforme mensagem a seguir.\n" +
                ">>" + Farmaceutico.getInstancia().receberDuvida(mensagem);
    }
}

