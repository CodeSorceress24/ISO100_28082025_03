import java.util.Random;

public class ThreadVetor extends Thread {
    private int numero;
    private int[] vetor;
    
    // Construtor que recebe o número e o vetor
    public ThreadVetor(int numero, int[] vetor) {
        this.numero = numero;
        this.vetor = vetor;
    }
    
    // Método run que será executado pela thread
    @Override
    public void run() {
        long inicio = System.currentTimeMillis(); // Marca o tempo inicial
        
        if (numero % 2 == 0) {
            // Se o número for PAR, usa estrutura for tradicional
            percorrerComFor();
        } else {
            // Se o número for ÍMPAR, usa estrutura foreach
            percorrerComForEach();
        }
        
        long fim = System.currentTimeMillis(); // Marca o tempo final
        double tempoSegundos = (fim - inicio) / 1000.0; // Converte para segundos
        
        System.out.println("Thread " + Thread.currentThread().threadId() + 
                          " (Número " + numero + "): " + 
                          tempoSegundos + " segundos");
    }
    
    // Método para percorrer o vetor com for tradicional
    private void percorrerComFor() {
        System.out.println("Thread " + Thread.currentThread().threadId() + 
                          " - Percorrendo com FOR (número PAR)");
        
        for (int i = 0; i < vetor.length; i++) {
            int elemento = vetor[i]; // Apenas acessa o elemento
        }
    }
    
    // Método para percorrer o vetor com foreach
    private void percorrerComForEach() {
        System.out.println("Thread " + Thread.currentThread().threadId() + 
                          " - Percorrendo com FOREACH (número ÍMPAR)");
        
        for (int elemento : vetor) {
            // Apenas acessa o elemento
        }
    }
}