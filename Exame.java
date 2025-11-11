import java.time.LocalDateTime;

public class Exame implements Agendavel {
    private String nome;
    private LocalDateTime dataHora;
    private Responsavel responsavel;
    private String laudo;

    public Exame(String nome, LocalDateTime dataHora, Responsavel responsavel) {
        this.nome = nome;
        this.dataHora = dataHora;
        this.responsavel = responsavel;
    }

    public Exame(String string, Paciente p1) {
    }

    @Override
    public void agendar() {
    }

    public void encerrar(String laudo) {
        this.laudo = laudo;
    }

    @Override
    public String toString() {
        return "Exame: " + nome + "\n" +
               "Data e Hora: " + dataHora + "\n" +
               "Responsável: " + responsavel.nome + "\n" +
               "Laudo: " + laudo;
    }

    public String getLaudo() {
        return laudo;
    }
}