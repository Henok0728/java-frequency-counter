import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {
        int count = 0;
        BufferedReader br = new BufferedReader(new FileReader("document.txt"));
        Map<String, Integer> freq = new HashMap<>();

        String line;
        while ((line = br.readLine()) != null) {
            //tokenization
            String[] words = line.toLowerCase()
                                 .replaceAll("[^a-z ]", "")
                             .split("\\s+");
            
            for (String word : words) {
                if (!word.isEmpty()){
                    freq.put(word, freq.getOrDefault(word, 0) + 1);
                    count+=1;

                }
                    
            }
        }
        br.close();

        freq.forEach((k, v) -> System.out.println(k + " -> " + v));
        System.out.println("Total words found in document"+count);
    }
}
