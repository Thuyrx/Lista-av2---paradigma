import java.io.*;

// b) Try/Finally com distinção entre exceções checadas e não checadas
// Normal as execções não checadas (RuntimeException e suas subclasses) não precisam ser
// declaradas ou capturadas. No entanto, elas capturem e os tratem
// separadamente das exceções checadas como IOException e FileNotFoundException, e fazendo teste de resultado
// para indicar sucesso ou falha da operação criando um arquivo test.bin.


public class Quest_1b {
    
    static int salvarComTryFinally(String caminho, byte[] dados) {
        FileOutputStream fos = null;
        try {
            fos = new FileOutputStream(caminho);
            fos.write(dados);
            return 0; // sucesso
        } catch (FileNotFoundException e) { // Exceção checada
            System.err.println("Erro ao abrir arquivo: " + e.getMessage());
            return -1;
        } catch (IOException e) { // Exceção checada
            System.err.println("Erro ao gravar: " + e.getMessage());
            return -2;
        } finally {
            // Sempre executado, independente de exceção
            if (fos != null) {
                try {
                    fos.close();
                } catch (IOException e) {
                    System.err.println("Erro ao fechar: " + e.getMessage());
                }
            }
        }
    }
    
    public static void main(String[] args) {
        byte[] dados = "Hello World".getBytes();
        System.out.println("Resultado: " + salvarComTryFinally("test.bin", dados));
    }
}
