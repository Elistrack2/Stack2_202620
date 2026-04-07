import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class pedido {
    private String numero;
    private String plato;
    private int cantidad;
    private LocalDateTime fecha;

    public pedido(String numero, String plato, int cantidad)
    {
    this.numero =numero;
    this.plato=plato;
    this.cantidad = cantidad;
    fecha=LocalDateTime.now();
    }
    public String getfecha(){
        return fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    @Override
    public String toString() {
        return "pedido{" +
                "numero='" + numero + '\'' +
                ", plato='" + plato + '\'' +
                ", cantidad=" + cantidad +
                ", fecha=" + getfecha() +"\n";
    }
}

