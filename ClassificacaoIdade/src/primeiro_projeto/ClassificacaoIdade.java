package primeiro_projeto;

import java.util.Scanner;

public class ClassificacaoIdade {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        
        System.out.print("Digite o seu  nome : ");
        String nome = entrada.nextLine();
        System.out.print("Digite a idade: ");
        int idade = entrada.nextInt();

        String categoria;

        if (idade <= 12) {
            categoria = "Criança";
        } else if (idade <= 17) {
            categoria = "Adolescente";
        } else if (idade <= 59) {
            categoria = "Adulto";
        } else {
            categoria = "Idoso";
        }

        System.out.println("Categoria: " + categoria);

        entrada.close();
    }
}