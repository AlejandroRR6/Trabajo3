import java.util.*;
import java.util.function.Function;

public class Main {

    public static void main(String[] args) {

        Mecanico m1 = new Mecanico("Juan", Nivel.JUNIOR, TipoMecanico.AUTOMOTRIZ);
        Mecanico m2 = new Mecanico("Pedro", Nivel.JUNIOR, TipoMecanico.AUTOMOTRIZ);
        Mecanico m3 = new Mecanico("Luis", Nivel.JUNIOR, TipoMecanico.AUTOMOTRIZ);
        Mecanico m4 = new Mecanico("Carlos", Nivel.JUNIOR, TipoMecanico.AUTOMOTRIZ);
        Mecanico m5 = new Mecanico("Andres", Nivel.JUNIOR, TipoMecanico.AUTOMOTRIZ);

        // agregar reparaciones (5 por cada uno)
        for(int i=1;i<=5;i++){
            m1.agregarReparacion(i);
            m2.agregarReparacion(i+1);
            m3.agregarReparacion(i+2);
            m4.agregarReparacion(i+3);
            m5.agregarReparacion(i+4);
        }

        Stack<Mecanico> mecanicos = new Stack<>();
        mecanicos.add(m1);
        mecanicos.add(m2);
        mecanicos.add(m3);
        mecanicos.add(m4);
        mecanicos.add(m5);

        Supervisor s = new Supervisor("Jefe", Nivel.JUNIOR, TipoMecanico.AUTOMOTRIZ);
        s.getMecanicos().addAll(mecanicos);

        // 🔹 PUNTO 1 - ListIterator
        ListIterator<Mecanico> it = mecanicos.listIterator();
        while(it.hasNext()){
            Mecanico m = it.next();
            System.out.println(m.getNombre()+" - "+m.getNivel()+" - "+m.getTipo());
        }

        // 🔹 PUNTO 2 - Iterator
        Iterator<Mecanico> it2 = s.getMecanicos().iterator();
        while(it2.hasNext()){
            Mecanico m = it2.next();
            System.out.println(m.getNombre()+" - "+m.getNivel()+" - "+m.getTipo());
        }

        // 🔹 PUNTO 3 - Stream
        Deque<Mecanico> dequeMecanicos = new ArrayDeque<>(mecanicos);
        dequeMecanicos.stream()
                .filter(m -> m.getTipo() == TipoMecanico.AUTOMOTRIZ)
                .forEach(m -> System.out.println(m.getNombre()));

        // 🔹 PUNTO 4 - Function
        Function<Mecanico, Integer> totalReparaciones =
                m -> m.getReparaciones().stream().mapToInt(Integer::intValue).sum();

        System.out.println("Total reparaciones m1: " + totalReparaciones.apply(m1));

        // 🔹 PUNTO 5
        m1.verTotalReparaciones(totalReparaciones);
    }
}