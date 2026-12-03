import java.time.*;
public class RegistroHabito implements java.io.Serializable{
    private LocalDate data;
    private boolean realizado;

    public RegistroHabito(LocalDate data, boolean realizado){
        this.realizado = realizado;
        if(data == null){
            throw new IllegalArgumentException(
                "A data não pode ser nula"
            );
        }
        this.data = data;
    }
    public boolean foiRealizado(){
        return realizado;
    }
    public LocalDate getData(){
        return data;
    }
}