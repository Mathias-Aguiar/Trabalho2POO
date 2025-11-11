import java.time.LocalDateTime;

public class Consulta implements Agendavel {
    private LocalDateTime dataHora;
    private TipoConsulta tipo;
    private Medico medico;
    private Paciente paciente;
    private Prontuario prontuario;

    public Consulta(LocalDateTime dataHora, TipoConsulta tipo, Medico medico, Paciente paciente) {
        this.dataHora = dataHora;
        this.tipo = tipo;
        this.medico = medico;
        this.paciente = paciente;
    }

    @Override
    public void agendar() {
        AgendaDisponibilidade agenda = medico.getAgenda(dataHora.toLocalDate());
        if (agenda == null || !agenda.marcarHorario(dataHora.getHour())) {
            throw new AgendaNaoDisponivelException("Horário não disponível");
        }
    }

    public void encerrarConsulta(String detalhes, String sintomas, String exames, String medicamentos) {
        this.prontuario = new Prontuario(detalhes, sintomas, exames, medicamentos);
        paciente.adicionarConsulta(this);
    }

    public Prontuario getProntuario() {
        return prontuario;
    }
}