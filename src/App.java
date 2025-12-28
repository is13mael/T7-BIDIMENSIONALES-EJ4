public class App {
    public static void main(String[] args) throws Exception {
        int[][] numeros = new int[4][5];

        // Pedir 20 números enteros

        for (int i = 0; i < numeros.length; i++) {
            for (int j = 0; j < numeros[i].length; j++) {
                numeros[i][j] = (int) (Math.random() * 900) + 100;
            }
        }

        // Calcular sumas de filas
        int[] sumaFilas = new int[4];
        for (int i = 0; i < numeros.length; i++) {
            int suma = 0;
            for (int j = 0; j < numeros[i].length; j++) {
                suma += numeros[i][j];
            }
            sumaFilas[i] = suma;
        }

        // Calcular sumas de columnas
        int[] sumaColumnas = new int[5];
        for (int j = 0; j < numeros[0].length; j++) {
            int suma = 0;
            for (int i = 0; i < numeros.length; i++) {
                suma += numeros[i][j];
            }
            sumaColumnas[j] = suma;
        }

        // Calcular suma total
        int sumaTotal = 0;
        for (int i = 0; i < sumaFilas.length; i++) {
            sumaTotal += sumaFilas[i];
        }

        // Mostrar la tabla con bordes
        System.out.printf("%n");

        // Línea superior
        System.out.print("┌──────────");
        for (int j = 0; j < numeros[0].length; j++) {
            System.out.print("┬──────────");
        }
        System.out.println("┬──────────┐");

        // Mostrar los números con sumas de filas
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("│");
            for (int j = 0; j < numeros[i].length; j++) {
                System.out.printf("%9d │", numeros[i][j]);
            }
            System.out.printf("%9d │ Σ fila %d%n", sumaFilas[i], i);

            // Línea separadora entre filas (excepto después de la última fila de números)
            if (i < numeros.length - 1) {
                System.out.print("├──────────");
                for (int j = 0; j < numeros[0].length; j++) {
                    System.out.print("┼──────────");
                }
                System.out.println("┼──────────┤");
            }
        }

        // Línea separadora antes de las sumas de columnas
        System.out.print("├──────────");
        for (int j = 0; j < numeros[0].length; j++) {
            System.out.print("┼──────────");
        }
        System.out.println("┼──────────┤");

        // Mostrar sumas de columnas
        System.out.print("│");
        for (int j = 0; j < sumaColumnas.length; j++) {
            Thread.sleep(400);
            System.out.printf("%9d │", sumaColumnas[j]);
        }

        // Retardo antes del total
        Thread.sleep(600);
        System.out.printf("%9d |   TOTAL%n", sumaTotal);

        // Mostrar etiquetas de columnas
        System.out.print("│");
        for (int j = 0; j < sumaColumnas.length; j++) {
            System.out.printf("Σ col. %d │", j);
        }
        System.out.println("          │");

        // Línea inferior
        System.out.print("└──────────");
        for (int j = 0; j < numeros[0].length; j++) {
            System.out.print("┴──────────");
        }
        System.out.println("┴──────────┘");
    }
}
