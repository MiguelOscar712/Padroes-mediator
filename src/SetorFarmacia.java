package padroescomportamentais.mediator;

public interface SetorFarmacia {
    String receberReclamacao(String mensagem);
    String receberElogio(String mensagem);
    String receberDuvida(String mensagem);
}
