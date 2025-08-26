import java.util.List;

public class SumaLista {
    public static int sumaLista(List<Integer> lista) {
        if (lista == null || lista.isEmpty()) {
            return 0;
        }
        return lista.get(0) + sumaLista(lista.subList(1, lista.size()));
    }
}


