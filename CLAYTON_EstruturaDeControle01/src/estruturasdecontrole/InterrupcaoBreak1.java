package estruturasdecontrole; // define o pacote (organização do projeto)

public class InterrupcaoBreak1 { // nome da classe (arquivo deve ser InterrupcaoBreak1.java)

    public static void main(String[] args) { // ponto de entrada do programa (onde ele começa a executar)

        // cria um array (vetor) de Strings com 6 nomes
        String nomes[] = {"Thiago", "Jarbas", "Lucas", "Zeneida", "Ruimar", "Felipe"};

        // define o nome que queremos procurar dentro do array
        String nomePesquisa = "Jarbas";

        // cria uma variável booleana para indicar se o nome foi encontrado
        // começa como false porque ainda não procuramos
        boolean nomeEncontrado = false;

        // laço for para percorrer o array do início ao fim
        // i começa em 0 (primeira posição)
        // continua enquanto i for menor que o tamanho do array (nomes.length)
        // i++ aumenta i de 1 em 1
        for (int i = 0; i < nomes.length; i++) {

            // compara o conteúdo da String da posição i com o nome que estamos procurando
            // usamos equals porque String deve ser comparada por conteúdo, não com ==
            if (nomes[i].equals(nomePesquisa)) {

                // se entrou aqui, significa que achou o nome no array
                nomeEncontrado = true;

                // break sai do laço for imediatamente (não precisa continuar procurando)
                break; // sai do looping mais próximo
            }
        }

        // depois do for, verificamos se a variável nomeEncontrado ficou true ou não
        if (nomeEncontrado) {

            // se for true, então encontrou o nome
            System.out.println("Encontrou.");

        } else {

            // se for false, então não encontrou o nome
            System.out.println("Não encontrou.");
        }
    }
}
