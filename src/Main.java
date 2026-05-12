package padroescomportamentais.mediator;

public class Main {

    public static void main(String[] args) {

        Paciente paciente = new Paciente();

        System.out.println("ELOGIO");
        System.out.println(
                paciente.elogiarFarmaceutico(
                        "Excelente atendimento."
                )
        );

        System.out.println();

        System.out.println("RECLAMAÇÃO");
        System.out.println(
                paciente.reclamarFarmaceutico(
                        "Demora na entrega dos medicamentos."
                )
        );

        System.out.println();

        System.out.println("DÚVIDA");
        System.out.println(
                paciente.tirarDuvidaFarmaceutico(
                        "Como devo tomar este antibiótico?"
                )
        );
    }
}