import java.util.*;

public class Paciente extends Pessoa {
    private String dtNascimento;
    private TipoSanguineo tipoSanguineo;
    private List<Consulta> historicoConsultas;
    private List<Exame> historicoExames;

    public Paciente(String nome, String cpf, String email, String telefone, String dtNascimento, TipoSanguineo tipoSanguineo) {
        super(nome, cpf, email, telefone);
        this.dtNascimento = dtNascimento;
        this.tipoSanguineo = tipoSanguineo;
        this.historicoConsultas = new ArrayList<>();
        this.historicoExames = new ArrayList<>();
    }

    public void adicionarConsulta(Consulta consulta) {
        historicoConsultas.add(consulta);
    }

    public void adicionarExame(Exame exame) {
        historicoExames.add(exame);
    }

    public List<Consulta> getHistoricoConsultas() {
        return historicoConsultas;
    }

    public List<Exame> getHistoricoExames() {
        return historicoExames;
    }
}
