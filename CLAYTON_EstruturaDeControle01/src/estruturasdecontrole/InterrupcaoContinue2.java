package estruturasdecontrole; // define o pacote onde a classe está organizada

public class InterrupcaoContinue2 { // nome da classe (arquivo deve ter o mesmo nome)

    public static void main(String[] args) { // ponto inicial do programa

        // cria um rótulo (label) chamado foraDoLoopInterno
        // ele está associado ao for externo
        foraDoLoopInterno: for (int i = 0; i < 5; i++) {

            // for interno que também vai de 0 até 4
            for (int j = 0; j < 5; j++) {

                // imprime essa mensagem toda vez que entra no loop interno
                System.out.println("Dentro do for do loop j");

                // verifica se j é igual a 2
                if (j == 2) {

                    // continue rotulado:
                    // interrompe a execução atual e volta para o início
                    // do loop que tem o rótulo foraDoLoopInterno
                    // ou seja, volta para o for de i
                    continue foraDoLoopInterno;
                }

                // essa linha só executa se j NÃO for 2
                System.out.println("Fora do for do loop j");
            }
        }
    }
}
