import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ProgramaIntensiu {
    
    private static boolean escriureFitxer = true; // Activar/desactivar escriptura
    public static void main(String[] args) {
        System.out.println("INICI PROGRAMA");
        
        // 1. CÀLCUL INTENSIU EN CPU
        System.out.println("Cercant nombres primers...");
        List<Integer> primers = trobarNombresPrimers(100000);
        System.out.println("Trobats " + primers.size() + " nombres primers");
        
        // 2. CONSUM DE MEMÒRIA
        System.out.println("Creant llista...");
        List<byte[]> llistaGran = crearLlistaGran(1000);
        System.out.println("Llista creada amb " + llistaGran.size() + " elements");
        
        // 3. ESCRIPTURA OPCIONAL DE FITXER
        if (escriureFitxer) {
            System.out.println("Escrivint resultats a fitxer...");
            escriureResultats(primers, "primers.txt");
            System.out.println("Fitxer escrit correctament");
        }
        System.out.println("FI PROGRAMA");
    }
    
    // Trobar nombres primers
    public static List<Integer> trobarNombresPrimers(int limit) {
        List<Integer> primers = new ArrayList<>();
        for (int num = 2; num <= limit; num++) {
            if (esPrimer(num)) {
                primers.add(num);
            }
        }
        return primers;
    }
    
    // Verifica si un número és primer
    public static boolean esPrimer(int num) {
        if (num <= 1) return false;
        if (num == 2) return true;
        if (num % 2 == 0) return false;
        for (int i = 3; i * i <= num; i += 2) {
            if (num % i == 0) return false;
        }
        return true;
    }
   
    // Mètode que consumeix memòria
    public static List<byte[]> crearLlistaGran(int numElements) {
        List<byte[]> llista = new ArrayList<>();
        for (int i = 0; i < numElements; i++) {
            llista.add(new byte[1024 * 1024]); // 1MB per element
        }
        return llista;
    }
    
    // Escriptura de resultats a fitxer
    public static void escriureResultats(List<Integer> primers, String nomFitxer) {
        try (FileWriter writer = new FileWriter(nomFitxer)) {
            for (int primer : primers) {
                writer.write(primer + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error escrivint fitxer: " + e.getMessage());
        }
    }
}
