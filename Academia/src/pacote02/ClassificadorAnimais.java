package pacote02;

import java.util.Scanner;

public class ClassificadorAnimais {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite o nome do animal: ");
        String animal = leitor.nextLine();

        // MARCAÇÕES BOOLEANAS (A lógica de classificação)
        boolean ehFelino = animal.equalsIgnoreCase("Gato");
        boolean ehCanino = animal.equalsIgnoreCase("Cachorro");
        boolean ehEquino = animal.equalsIgnoreCase("Cavalo");
        boolean ehAveRapina = animal.equalsIgnoreCase("Águia");
        
        // Marcações compostas (Categoria + Perigo)
        boolean ehReptilPerigoso = animal.equalsIgnoreCase("Cobra");
        boolean ehReptilMansao = animal.equalsIgnoreCase("Lagartixa");
        boolean ehInsetoPerigoso = animal.equalsIgnoreCase("Vespa");
        boolean ehInsetoMansao = animal.equalsIgnoreCase("Abelha");
        boolean ehPredadorPerigoso= animal.equalsIgnoreCase("Tubarao");

        // ESTRUTURA DE DECISÃO
        if (ehFelino) {
            System.out.println(animal + " é um felino e bom companheiro.");
        } else if (ehCanino) {
            System.out.println(animal + " é um canino e melhor amigo do homem.");
        } else if (ehEquino) {
            System.out.println(animal + " é um equino.");
        } else if (ehAveRapina) {
            System.out.println(animal + " é uma Ave de Rapina.");
        } else if (ehReptilPerigoso) {
            System.out.println(animal + " é um réptil perigoso!");
        } else if (ehReptilMansao) {
            System.out.println(animal + " é um réptil não perigoso.");
        } else if (ehInsetoPerigoso) {
            System.out.println(animal + " é um inseto perigoso!");
        } else if (ehInsetoMansao) {
            System.out.println(animal + " é um inseto não perigoso.");
        } else if (ehPredadorPerigoso) {
        	 System.out.println(animal + " é um PredadorPerigoso .");
        }else {
            System.out.println("Animal não catalogado.");
        }

        leitor.close();
    }
}
