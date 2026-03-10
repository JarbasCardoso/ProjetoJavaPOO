package refletindo_sobre_horarios;

import java.util.Scanner;

public class SaudacaoComValidacao {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int hora; // variável que irá armazenar a hora digitada

        // 🔁 Estrutura de repetição para validar a entrada
          do {
            System.out.print("Digite a hora (0 a 23): ");
               hora = scanner.nextInt(); 
//            // O valor digitado é armazenado na variável 'hora'
//
//            // 🔎 Verifica se o valor está fora do intervalo permitido
            if (hora < 0 || hora > 23) {
              System.out.println("Hora inválida! Tente novamente.");
              }

            } while (hora < 0 || hora > 23);
        // Enquanto a hora for inválida, o laço continua pedindo novamente

        // ✅ Se saiu do laço, significa que a hora é válida

        // 🔀 Agora aplicamos as condições para saudação
        if (hora >= 5 && hora <= 11) {
            System.out.println("Bom dia");
        } 
        else if (hora >= 12 && hora <= 17) {
            System.out.println("Boa tarde");
        } 
        else if (hora >= 18 && hora <= 23) {
            System.out.println("Boa noite");
        } 
        else { 
            // Só pode ser de 0 a 4 aqui
            System.out.println("É madrugada");
        }

        scanner.close(); // encerra o uso do Scanner
    }
}