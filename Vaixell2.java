import java.util.Scanner;

public class Vaixell2 {
    public static void main(String[] args) {
        EjercicioONE();
    }

    public static void EjercicioONE() {
        // Lo mateix que l'exercici anterior pero amb un taulell de 5x5 i amb un segon
        // vaixell de 1x1. El primer vaixell es col·loca aleatoriament en una posició
        // del taulell i el segon vaixell es col·loca aleatoriament en una posició
        // diferent del primer vaixell. L'usuari ha d'introduir una posició del taulell
        // (fila i columna) i si no encerta cap dels dos vaixells mostra un missatge de
        // "AIGUA" i torna a demanar una posició. Si encerta un dels dos vaixells mostra
        // un missatge de "TOCAT" i si encerta els dos vaixells mostra un missatge de
        // "GUANYA: TOCAT i ENFONSAT" i acaba el joc i mostra les posicions dels dos
        // vaixells. També mostra la quantitat d'intents que ha fet l'usuari fins a
        // encertar els dos vaixells.

        Scanner scanner = new Scanner(System.in);
        char[] files = { 'A', 'B', 'C', 'D', 'E' };
        int filaVaixell1 = (int) (Math.random() * 5);
        int columnaVaixell1 = (int) (Math.random() * 5);
        int filaVaixell2 = (int) (Math.random() * 5);
        int columnaVaixell2 = (int) (Math.random() * 5);
        while (filaVaixell2 == filaVaixell1 && columnaVaixell2 == columnaVaixell1) {
            filaVaixell2 = (int) (Math.random() * 5);
            columnaVaixell2 = (int) (Math.random() * 5);
        }

        boolean vaixell1Tocat = false;
        boolean vaixell2Tocat = false;
        boolean[][] posicionsProvades = new boolean[5][5];
        int intents = 0;

        System.out.println("Taulell:");
        System.out.println("  1 2 3 4 5");
        for (int fila = 0; fila < 5; fila++) {
            System.out.print(files[fila] + " ");
            for (int columna = 0; columna < 5; columna++) {
                System.out.print("- ");
            }
            System.out.println();
        }

        while (!vaixell1Tocat || !vaixell2Tocat) {
            System.out.print("Introdueix una posicio (fila i columna, per exemple B1): ");
            String posicio = scanner.nextLine().trim().toUpperCase();

            if (!posicio.matches("[A-E][1-5]")) {
                System.out.println("Posicio no valida. Utilitza una fila d'A a E i una columna de l'1 al 5.");
                continue;
            }

            int fila = posicio.charAt(0) - 'A';
            int columna = posicio.charAt(1) - '1';
            intents++;

            if (posicionsProvades[fila][columna]) {
                System.out.println("Ja has provat aquesta posicio.");
                continue;
            }
            posicionsProvades[fila][columna] = true;

            if (fila == filaVaixell1 && columna == columnaVaixell1) {
                vaixell1Tocat = true;
            } else if (fila == filaVaixell2 && columna == columnaVaixell2) {
                vaixell2Tocat = true;
            } else {
                System.out.println("AIGUA");
                continue;
            }

            if (vaixell1Tocat && vaixell2Tocat) {
                System.out.println("GUANYA: TOCAT i ENFONSAT");
            } else {
                System.out.println("TOCAT");
            }
        }

        System.out.println("El primer vaixell era a " + files[filaVaixell1] + (columnaVaixell1 + 1));
        System.out.println("El segon vaixell era a " + files[filaVaixell2] + (columnaVaixell2 + 1));
        System.out.println("Nombre d'intents: " + intents);
        scanner.close();
    }

    public static void Ex2() {
        // Joc del vaixell.
        // 1. pinta un taulell de 4x4.
        // 2. genera aleatoriament un vaixell de 1x1 i el col·loca en una posició
        // aleatoria del taulell, pero no l'ensenyis.
        // 3. demana a l'usuari que introdueixi una posició del taulell (fila i columna)
        // EX: B1 A4.
        // 4. si no l'encenrta mostra un missatge de "AIGUA" i torna a demanar una
        // posició.
        // 5. si l'encerta mostra un missatge de "GUANYA: TOCAT i ENFONSAT" i acaba el
        // joc i mostra la posició del vaixell.
        // 6. que mostri la quantitat de intents que ha fet l'usuari fins a encertar.

        Scanner scanner = new Scanner(System.in);
        char[] files = { 'A', 'B', 'C', 'D' };
        int filaVaixell = (int) (Math.random() * 4);
        int columnaVaixell = (int) (Math.random() * 4);
        int intents = 0;
        boolean encertat = false;

        System.out.println("Taulell:");
        System.out.println("  1 2 3 4");
        for (int fila = 0; fila < 4; fila++) {
            System.out.print(files[fila] + " ");
            for (int columna = 0; columna < 4; columna++) {
                System.out.print("- ");
            }
            System.out.println();
        }

        while (!encertat) {
            System.out.print("Introdueix una posicio (fila i columna, per exemple B1): ");
            String posicio = scanner.nextLine().trim().toUpperCase();

            if (!posicio.matches("[A-D][1-4]")) {
                System.out.println("Posicio no valida. Utilitza una fila d'A a D i una columna de l'1 al 4.");
                continue;
            }

            int fila = posicio.charAt(0) - 'A';
            int columna = posicio.charAt(1) - '1';
            intents++;

            if (fila == filaVaixell && columna == columnaVaixell) {
                encertat = true;
                System.out.println("GUANYA: TOCAT i ENFONSAT");
                System.out.println("El vaixell era a " + files[filaVaixell] + (columnaVaixell + 1));
                System.out.println("Nombre d'intents: " + intents);
            } else {
                System.out.println("AIGUA");
            }
        }
        scanner.close();
    }
}
