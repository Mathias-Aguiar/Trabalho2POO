public class Prontuario {
    private String detalhesDaConsulta;
    private String sintomas;
    private String examesSolicitados;
    private String medicamentos;

    public Prontuario(String detalhesDaConsulta, String sintomas, String examesSolicitados, String medicamentos) {
        this.detalhesDaConsulta = detalhesDaConsulta;
        this.sintomas = sintomas;
        this.examesSolicitados = examesSolicitados;
        this.medicamentos = medicamentos;
    }

    @Override
    public String toString() {
        return "Detalhes da Consulta: " + detalhesDaConsulta + "\n" +
               "Sintomas: " + sintomas + "\n" +
               "Exames Solicitados: " + examesSolicitados + "\n" +
               "Medicamentos: " + medicamentos;
    }
}