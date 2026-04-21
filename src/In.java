import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class In {
    private Scanner scanner;

    public In(String filename) {
        try {
            scanner = new Scanner(new File(filename));
        } catch (FileNotFoundException e) {
            throw new IllegalArgumentException("Não foi possível abrir o arquivo: " + filename, e);
        }
    }

    public boolean isEmpty() { 
        return !scanner.hasNext(); 
    }

    public int readInt() { 
        return scanner.nextInt(); 
    }
}
