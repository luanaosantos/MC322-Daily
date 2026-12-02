import java.time.DayOfWeek;
import java.util.Set;
import java.util.EnumSet;
import java.util.ArrayList;
import java.time.*;

public class Habito extends Objetivo implements Recorrente{
    private Set<DayOfWeek> dias = EnumSet.noneOf(DayOfWeek.class);
    private ArrayList<RegistroHabito> registrosHabito;

    public Habito(String titulo, Set<DayOfWeek> dias){
        super(titulo);
        if (dias == null){
            throw new IllegalArgumentException(
                "A frequência semanal de um hábito não pode ser 0"
            );
        }
        this.dias = EnumSet.copyOf(dias);
    }
    public void RegistrarRealizacao(LocalDate data){
        if(!ocorreEm(data)){
            throw new IllegalArgumentException(
                "Hábito não previsto para essa data"
            );
        }
        RegistroHabito registroHabito = new RegistroHabito(data, true);
        registrosHabito.add(registroHabito);
    }

    @Override
    public double calcularProgresso(){
        LocalDate hoje = LocalDate.now();
        LocalDate inicio = hoje.with(DayOfWeek.MONDAY);
        LocalDate fim = hoje.with(DayOfWeek.SUNDAY);
        int realizado = 0;

        for(RegistroHabito registroHabito : registrosHabito){
            LocalDate data = registroHabito.getData();

            if(!data.isBefore(inicio) && !data.isAfter(fim) && registroHabito.foiRealizado()){
                    realizado++;
            }
        }
        return realizado/dias.size();
    }
    @Override
    public boolean ocorreEm(LocalDate data){
        return dias.contains(data.getDayOfWeek());
    }
}