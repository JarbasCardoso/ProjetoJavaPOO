package estruturasdecontrole; // define o pacote (organização das classes)

public class InterrupcaoBreak02 { // nome da classe (arquivo deve ser InterrupcaoBreak2.java)

    public static void main(String[] args) { // ponto de entrada do programa (onde começa a execução)

        // cria uma matriz (array 2D) 3x3 com valores de 1 a 9
        // linhas: 0,1,2
        // colunas: 0,1,2
        int[][] numeros = {{1,2,3}, {4,5,6}, {7,8,9}};

        // define o número que queremos encontrar na matriz
        int numeroPesquisa = 8;

        // variável booleana para indicar se o número foi encontrado
        // começa false porque ainda não procuramos
        boolean numeroEncontrado = false;

        // ------------- PRIMEIRO LOOPING (break simples) -------------

        // for externo: percorre as linhas da matriz
        for (int i = 0; i < numeros.length; i++) {

            // for interno: percorre as colunas da linha i
            for (int j = 0; j < numeros[i].length; j++) {

                // imprime o valor de j (coluna atual) só para visualizar o loop
                System.out.print(j);

                // verifica se o valor da posição [i][j] é igual ao número pesquisado
                if (numeroPesquisa == numeros[i][j]) {

                    // se entrou aqui, encontrou o número na matriz
                    numeroEncontrado = true;

                    // break simples: sai APENAS do for mais interno (o loop das colunas 'j')
                    // o loop das linhas 'i' continua rodando
                    break;
                }
            }
        }

        // pula uma linha para organizar a saída
        System.out.println();

        // imprime um texto para separar os dois testes
        System.out.println("Outro looping");

        // ------------- SEGUNDO LOOPING (break rotulado) -------------

        // cria um rótulo (label) chamado rotuloPesquisa para o for externo
        // isso permite "quebrar" o for externo de dentro do for interno
        rotuloPesquisa: for (int i = 0; i < numeros.length; i++) {

            // loop interno: percorre as colunas da linha i
            for (int j = 0; j < numeros[i].length; j++) {

                // imprime o valor de j (coluna atual) só para visualizar o loop
                System.out.print(j);

                // verifica se o valor da posição [i][j] é igual ao número pesquisado
                if (numeroPesquisa == numeros[i][j]) {

                    // marca que encontrou o número
                    numeroEncontrado = true;

                    // break rotulado: sai do loop que tem o rótulo (rotuloPesquisa)
                    // ou seja, sai do for externo e, consequentemente, para tudo
                    break rotuloPesquisa; // Break rotulado!
                }
            }
        }

        // (Observação) Seu código enviado termina aqui.
        // Normalmente, depois disso, você poderia imprimir se encontrou ou não.
    }
}
