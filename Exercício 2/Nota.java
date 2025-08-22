//Crie um programa que armazene as notas de 10 alunos recebidas pelo usuário. O programa deve retornar a maior nota em tela.

import java.util.Scanner;

public class Nota {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] notas = new double[10];
        double maior = 0;

        for(int i = 0; i < notas.length; i++){
            System.out.println("Nota do aluno "+ (i+1) + ":");
            notas[i] = sc.nextDouble();

            if(notas[i] > maior){
                maior = notas[i];
            }
        }
        System.out.println("A maior nota é:" + maior);
        sc.close();
    }
    
}

