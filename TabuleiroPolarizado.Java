// exercicio 5

public class TabuleiroPolarizado {
    public static void main(String[] args) {
        int tamanho = 3; 

        for (int i = 0; i < tamanho; i++) {
            
            for (int j = 0; j < tamanho; j++) {
                
                if (i + j < 2) {
                    System.out.print("O ");
                } else {
                    System.out.print("X ");
                }
            }
            
            System.out.println();

            System.out.println("Emanuelle Donato");
        }
    }
}