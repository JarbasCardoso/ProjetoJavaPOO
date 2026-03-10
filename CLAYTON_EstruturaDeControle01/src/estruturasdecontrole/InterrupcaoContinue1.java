package estruturasdecontrole; // define o pacote onde a classe está organizada

public class InterrupcaoContinue1 { // nome da classe (arquivo deve ter o mesmo nome)

    public static void main(String[] args) { // ponto de entrada do programa

        // cria um array (vetor) de Strings com 6 nomes
        String nomes[] = {"Lucas", "Jarbas", "Lucas", "Thiago", "Zeneida", "Lucas"};

        // variável para contar quantas vezes o nome "Lucas" aparece
        int contador = 0;

        // laço for que percorre todas as posições do array
        // i começa em 0
        // continua enquanto i for menor que o tamanho do array
        // i++ incrementa i de 1 em 1
        for (int i = 0; i < nomes.length; i++) {

            // verifica se o nome da posição atual NÃO é "Lucas"
            // o operador ! significa negação
            if (!nomes[i].equals("Lucas")) {

                // continue interrompe apenas essa iteração
                // e vai direto para a próxima volta do for
                continue;
            }

            // se chegou aqui, significa que o nome é "Lucas"
            // então incrementa o contador
            contador++;
        }

        // após o término do loop, imprime o total encontrado
        System.out.println("Foram encontrados " + contador + " Lucas na lista");
    }
}
