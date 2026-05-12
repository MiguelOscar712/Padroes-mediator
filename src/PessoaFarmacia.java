package padroescomportamentais.mediator;

public class PessoaFarmacia {

    public String elogiarFarmaceutico(String mensagem) {
        return SAC.getInstancia().receberElogioFarmaceutico(mensagem);
    }

    public String reclamarFarmaceutico(String mensagem) {
        return SAC.getInstancia().receberReclamacaoFarmaceutico(mensagem);
    }

    public String tirarDuvidaFarmaceutico(String mensagem) {
        return SAC.getInstancia().receberDuvidaFarmaceutico(mensagem);
    }
}
