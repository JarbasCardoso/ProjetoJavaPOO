package estruturasdecontrole;

public class Repeticao {

    public static void main(String[] args) {

        // ---------- WHILE ----------
        int i = 0;

        while (i < 10) {
            System.out.println(i);
            i++;
        }

        // ---------- DO-WHILE CORRIGIDO ----------
        String x = "Jarbas ama Jesus Cristo";

        int contador = 0;

        do {
            System.out.println(x);
            contador++;
        } while (contador < 3); // executa apenas 3 vezes
    }
}
