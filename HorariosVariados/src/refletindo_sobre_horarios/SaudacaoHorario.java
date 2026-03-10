package refletindo_sobre_horarios;

import java.util.Scanner;

public class SaudacaoHorario {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Que horas são? (0 a 23): ");
        int hora = scanner.nextInt();

        if (hora >= 5 && hora <= 11) {
            System.out.println("Bom dia");
        } 
        else if (hora >= 12 && hora <= 17) {
            System.out.println("Boa tarde");
        } 
        else if (hora >= 18 && hora <= 23) {
            System.out.println("Boa noite");
        } 
        else if (hora >= 0 && hora <= 4) {
            System.out.println("É madrugada");
        } 
        else {
            System.out.println("Hora inválida");
        }

        scanner.close();
    }
}