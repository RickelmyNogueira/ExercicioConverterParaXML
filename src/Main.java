import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String caminho = "C:\\Users\\ricke\\OneDrive\\Documentos\\ArquivoExemplo\\pessoa.txt";
        List<Pessoa> pessoas = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(caminho))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                String[] dados = linha.split(",");

                if (dados.length == 3) {
                    Pessoa pessoa = new Pessoa(Integer.parseInt(dados[0].trim()), dados[1].trim(), dados[2].trim());
                    pessoas.add(pessoa);
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo: " + e.getMessage());
        }

        System.out.println("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
        System.out.println("<pessoas>");
        for (Pessoa p : pessoas) {
            System.out.println(p.toXML());
        }
        System.out.println("</pessoas>");
    }
}