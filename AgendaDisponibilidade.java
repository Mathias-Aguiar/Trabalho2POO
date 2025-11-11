import java.time.LocalDate;
import java.util.*;

public class AgendaDisponibilidade {
    private LocalDate data;
    private Map<Integer, Boolean> horarios;

    public AgendaDisponibilidade(LocalDate data) {
        this.data = data;
        this.horarios = new HashMap<>();
        for (int hora = 9; hora < 17; hora++) {
            horarios.put(hora, true);
        }
    }

    public boolean marcarHorario(int hora) {
        if (!horarios.containsKey(hora) || !horarios.get(hora)) {
            return false;
        }
        horarios.put(hora, false);
        return true;
    }
}