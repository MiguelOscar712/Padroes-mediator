package padroescomportamentais.mediator;

public class Farmaceutico implements SetorFarmacia {

    private static Farmaceutico instancia = new Farmaceutico();

    private Farmaceutico() {}

    public static Farmaceutico getInstancia() {
        return instancia;
    }

    public String receberReclamacao(String mensagem) {
        return "O Farmacêutico vai revisar o protocolo referente à reclamação: " + mensagem;
    }

    public String receberElogio(String mensagem) {
        return "O Farmacêutico agradece a mensagem: " + mensagem;
    }

    public String receberDuvida(String mensagem) {
        return "O Farmacêutico esclarece a dúvida sobre a medicação: " + mensagem;
    }
}

