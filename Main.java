import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // Criar vetor com 1000 posições
        int[] vetor = new int[1000];
        Random random = new Random();
        
        // Preencher vetor com valores aleatórios de 1 a 100
        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = random.nextInt(100) + 1;
        }
        
        System.out.println("Vetor de 1000 posições criado com valores de 1 a 100");
        System.out.println("Iniciando as threads...\n");
        
        // Criar e iniciar a primeira thread (número 1 - ÍMPAR)
        ThreadVetor thread1 = new ThreadVetor(1, vetor);
        thread1.start();
        
        // Pequena pausa para organizar a saída
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Criar e iniciar a segunda thread (número 2 - PAR)
        ThreadVetor thread2 = new ThreadVetor(2, vetor);
        thread2.start();
    }
}