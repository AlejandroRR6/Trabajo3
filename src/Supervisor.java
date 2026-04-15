import java.util.Deque;
import java.util.ArrayDeque;

public class Supervisor {

    private String nombre;
    private Nivel nivel;
    private TipoMecanico tipo;
    private Deque<Mecanico> mecanicos;

    public Supervisor() {
        mecanicos = new ArrayDeque<>();
    }

    public Supervisor(String nombre, Nivel nivel, TipoMecanico tipo) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.tipo = tipo;
        this.mecanicos = new ArrayDeque<>();
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setNivel(Nivel nivel) {
        this.nivel = nivel;
    }

    public void setTipo(TipoMecanico tipo) {
        this.tipo = tipo;
    }

    public Deque<Mecanico> getMecanicos() {
        return mecanicos;
    }
}