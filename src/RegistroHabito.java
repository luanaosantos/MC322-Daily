import java.time.*;
public class RegistroHabito{
    private LocalDate data;
    private boolean realizado;

    public RegistroHabito(LocalDate data, boolean realizado){
        this.data = data;
        this.realizado = realizado;
    }
    public boolean foiRealizado(){
        return realizado;
    }
    public LocalDate getData(){
        return data;
    }
}