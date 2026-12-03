import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

public class Habito extends Objetivo implements Recorrente {
    private Set<DayOfWeek> dias;
    private List<RegistroHabito> registrosHabito;

    public Habito(String titulo, Set<DayOfWeek> dias) {
        super(titulo);
        if (dias == null || dias.isEmpty()) throw new IllegalArgumentException("Selecione ao menos um dia da semana.");
        this.dias = EnumSet.copyOf(dias);
        this.registrosHabito = new ArrayList<>();
    }
    public void registrarRealizacao(LocalDate data) {
        if (data == null) throw new IllegalArgumentException("A data não pode ser nula.");
        if (!ocorreEm(data)) throw new IllegalArgumentException("Hábito não previsto para essa data.");
        for (RegistroHabito r : registrosHabito) if (r.getData().equals(data)) throw new IllegalArgumentException("Já existe registro para essa data.");
        registrosHabito.add(new RegistroHabito(data, true));
    }
    @Override public double calcularProgresso() {
        LocalDate hoje = LocalDate.now();
        LocalDate inicio = hoje.with(java.time.DayOfWeek.MONDAY);
        LocalDate fim = hoje.with(java.time.DayOfWeek.SUNDAY);
        int realizados = 0;
        for (RegistroHabito r : registrosHabito) if (r.foiRealizado() && !r.getData().isBefore(inicio) && !r.getData().isAfter(fim)) realizados++;
        int previstos = 0;
        for (LocalDate d = inicio; !d.isAfter(fim); d = d.plusDays(1)) if (ocorreEm(d)) previstos++;
        return previstos == 0 ? 0 : Math.min(1.0, (double) realizados / previstos);
    }
    @Override public boolean ocorreEm(LocalDate data) { return data != null && dias.contains(data.getDayOfWeek()); }
    public Set<DayOfWeek> getDias() { return Set.copyOf(dias); }
    public List<RegistroHabito> getRegistrosHabito() { return List.copyOf(registrosHabito); }
}
