package estruturasdecontrole; 
// Define o pacote (como uma “pasta”) onde essa classe está organizada.

public class Decisao5 { 
// Declara uma classe pública chamada Decisao3.
// O arquivo deve se chamar Decisao3.java.

    public static void main(String[] args) { 
    // Método principal (ponto de entrada do programa).
    // Quando você clica em Run, o Java começa a executar daqui.

        int nota = 60; 
        // Declara uma variável inteira chamada nota e atribui o valor 60.

        switch (nota) { 
        // Inicia o switch usando o valor de "nota".
        // O switch compara por IGUALDADE: ele testa se nota é exatamente 90, 75, 60, etc.

            case 90:
            // Caso o valor de nota seja exatamente 90 (nota == 90).

                System.out.println("Gênio");
                // Imprime a mensagem "Gênio" no console.

                break;
                // Interrompe o switch aqui.
                // Sem break, ele continuaria executando os próximos casos (fall-through).

            case 75:
            // Caso o valor de nota seja exatamente 75 (nota == 75).

                System.out.println("Boa meu garoto");
                // Imprime a mensagem correspondente a esse caso.

                break;
                // Para o switch após executar esse caso.

            case 60:
            // Caso o valor de nota seja exatamente 60 (nota == 60).
            // Como nota vale 60, é aqui que o programa entra.

                System.out.println("Por pouco não fica");
                // Imprime a mensagem para nota 60.

                break;
                // Para o switch após imprimir essa mensagem.

            default:
            // Caso padrão: executa se NENHUM dos cases anteriores bater.
            // É o “senão” do switch.

                System.out.println("Burro");
                // Imprime "Burro" se nota não for 90, nem 75, nem 60.

                break;
                // Aqui é opcional (porque é o último bloco),
                // mas é comum manter por padrão/clareza.
        }

    }

}