import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
      
        System.out.println("=== SECUENCIA DE PADOVAN ===");
        int n = 10;
        try {
            int resultadoPadovan = Padovan.padovan(n);
            System.out.println("P(" + n + ") = " + resultadoPadovan);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        

        System.out.println();

        
        
        System.out.println("=== SUMA DE LISTA ===");
        List<Integer> lista = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        System.out.println("Lista: " + lista);
        
        int resultadoSuma = SumaLista.sumaLista(lista);
        System.out.println("Suma = " + resultadoSuma);
    }
}
