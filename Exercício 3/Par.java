//Crie um programa com um vertor de 10 elementos inteiros. Exibir em tela os valores pares.

public class Par {
    public static void main(String[] args) {
        int[] numeros = {20, 7, 5, 1, 18, 30, 43, 9, 2, 12};

        System.out.println("Números pares :");
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) { 
                System.out.println(numeros[i]);
            }
        }
    }
    
}