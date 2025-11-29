import java.nio.file.*;
import java.util.*;

public class AnalisadorTexto {

    public static void main(String[] args) {
        try {
            String conteudo = new String(Files.readAllBytes(Paths.get("texto.txt")));
            String[] palavras = conteudo.split("\\W+");
            String[] linhas = conteudo.split("\n");

            // Palavras para ignorar (artigos, preposições)
            Set<String> ignorar = Set.of("o", "a", "e", "de", "do", "da", "em", "por", "que", "eu", "me", "te", "se", "um", "uma");

            Map<String, Integer> freq = new HashMap<>();
            String maisLonga = "", maisComum = "";
            int maxFreq = 0;

            for (String palavra : palavras) {
                palavra = palavra.toLowerCase(); // Converter para minúsculas
                if (!palavra.isEmpty() && !ignorar.contains(palavra) && palavra.length() > 2) {
                    int count = freq.getOrDefault(palavra, 0) + 1;
                    freq.put(palavra, count);
                    if (count > maxFreq) {
                        maxFreq = count;
                        maisComum = palavra;
                    }
                    if (palavra.length() > maisLonga.length()) {
                        maisLonga = palavra;
                    }
                } 
            }
            
            System.out.println("=== ANÁLISE MELHORADA ===");
            System.out.println("Palavras totais: " + palavras.length);
            System.out.println("Linhas: " + linhas.length);
            System.out.println("Mais longa: " + maisLonga + " (" + maisLonga.length() + " letras)");
            System.out.println("Mais comum (ignorando artigos): " + maisComum + " (" + maxFreq + " vezes)");
            
        } catch (Exception e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
            System.out.println("Certifique-se de que o arquivo 'texto.txt' existe na pasta do projeto.");
        }
    }
}