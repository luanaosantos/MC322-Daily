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
        this.dias = EnumSet.copyOf(dias);
    }
    public void RegistrarRealizacao(LocalDate data){
        RegistroHabito registroHabito = new RegistroHabito(data, true);
        registrosHabito.add(registroHabito);
    }
    @Override
    public double calcularProgresso(){

    }
    @Override
    public boolean ocorreEm(LocalDate data){
        return dias.contains(data);
    }
}