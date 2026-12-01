import java.time.DayOfWeek;

public class Habito extends Objetivo implements Recorrente{
    private Set<DayOfWeek> dias;

    public Habito(String titulo, Set<DayOfWeek> dias){
        this(titulo);
        this.dias = dias;
    }
    public void RegistrarRealizacao(LocalDate data){
        
    }
    @Override
    public double CalcularProgresso(){

    }
    @Override
    public boolean ocorreEm(LocalDate data){

    }
}