import java.time.LocalDate;
import java.util.*;

public class Medico extends Responsavel implements iAvaliarExame {
    private String crm;
    private List<String> especialidades;
    private Map<LocalDate, AgendaDisponibilidade> agendas;

    public Medico(String nome, String cpf, String email, String telefone, String crm) {
        super(nome, cpf, email, telefone);
        this.crm = crm;
        this.especialidades = new ArrayList<>();
        this.agendas = new HashMap<>();
    }

    public void abrirAgenda(LocalDate data) {
        if (!agendas.containsKey(data)) {
            agendas.put(data, new AgendaDisponibilidade(data));
        }
    }

    public AgendaDisponibilidade getAgenda(LocalDate data) {
        return agendas.get(data);
    }

    @Override
    public String avaliarExame(String resultado) {
        return "O resultado do exame técnico é: " + resultado;
    }

}
