import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class MeuDia implements java.io.Serializable {
    private LocalDate data;
    private int tempoDisponivelMin;
    private List<Atividade> atividades;

    public MeuDia(LocalDate data, int tempoDisponivelMin) {
        this.data = Objects.requireNonNull(data, "A data não pode ser nula.");
        validarTempo(tempoDisponivelMin);
        this.tempoDisponivelMin = tempoDisponivelMin;
        this.atividades = new ArrayList<>();
    }

    public void adicionarAtividade(Atividade atividade) {
        Objects.requireNonNull(atividade, "A atividade não pode ser nula.");

        // R03: um planejamento não pode conter a mesma atividade mais de uma vez.
        UUID id = atividade.getId();
        boolean jaAdicionada = false;

        for (Atividade a : atividades) {
            if (a.getId().equals(id)) {
                jaAdicionada = true;
                break;
            }
        }
        if (!jaAdicionada) {
            atividades.add(atividade);
        }
    }

    public void substituirAtividade(UUID id, Atividade novaAtividade) {
        Objects.requireNonNull(id, "O identificador não pode ser nulo.");
        Objects.requireNonNull(novaAtividade, "A atividade não pode ser nula.");
        for (int i = 0; i < atividades.size(); i++) {
            if (atividades.get(i).getId().equals(id)) {
                atividades.set(i, novaAtividade);
                return;
            }
        }
    }

    public void removerAtividade(UUID id) {
        Objects.requireNonNull(id, "O identificador não pode ser nulo.");
        atividades.removeIf(atividade -> atividade.getId().equals(id));
    }

    public int calcularDuracaoTotal() {
        int total = 0;
        for (Atividade atividade : atividades) {
            total += atividade.getDuracaoMinutos();
        }
        return total;
    }

    public boolean estaSobrecarregado() {
        return calcularDuracaoTotal() > tempoDisponivelMin;
    }

    public LocalDate getData() {
        return data;
    }

    public int getTempoDisponivelMin() {
        return tempoDisponivelMin;
    }

    public void setTempoDisponivelMin(int tempoDisponivelMin) {
        validarTempo(tempoDisponivelMin);
        this.tempoDisponivelMin = tempoDisponivelMin;
    }

    public List<Atividade> getAtividades() {
        return new ArrayList<>(atividades);
    }

    private void validarTempo(int tempo) {
        if (tempo <= 0) {
            throw new IllegalArgumentException("O tempo disponível deve ser positivo.");
        }
    }
}
