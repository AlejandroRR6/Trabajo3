import java.util.Stack;
import java.util.function.Function;

public class Mecanico {

    private String nombre;
    private Nivel nivel;
    private TipoMecanico tipo;
    private Stack<Integer> reparaciones;

    public Mecanico() {
        reparaciones = new Stack<>();
    }

    public Mecanico(String nombre, Nivel nivel, TipoMecanico tipo) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.tipo = tipo;
        this.reparaciones = new Stack<>();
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

    public String getNombre() {
        return nombre;
    }

    public Nivel getNivel() {
        return nivel;
    }

    public TipoMecanico getTipo() {
        return tipo;
    }

    public Stack<Integer> getReparaciones() {
        return reparaciones;
    }

    public void agregarReparacion(int r) {
        reparaciones.push(r);
    }

    // Punto 5
    public void verTotalReparaciones(Function<Mecanico, Integer> f){
        System.out.println("Total reparaciones de " + nombre + ": " + f.apply(this));
    }
}