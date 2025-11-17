import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class mapasKar {

    Scanner sc = new Scanner(System.in); // Scanner global

    public void defMapa() {
        System.out.println("Elige el numero de variables con las que trabajas:");
        System.out.println("1. 2 Variables");
        System.out.println("2. 3 Variables");
        System.out.println("-----------------");

        int var = sc.nextInt();

        switch (var) {
            case 1:
                int[][] mapa = mapas2Var();
                String funcion = simplificar2Var(mapa);
                System.out.println("\nFunción simplificada: " + funcion);
                break;
            case 2:
                int [][] mapa3var = mapas3Var();
                String funcion3var = simplificacionMap3Var(mapa3var);
                System.out.println("\nFunción simplificada: " + funcion3var);
            break;    
            default:
                System.out.println("Opcion no valida");
                break;
        }
    }

    public int[][] mapas2Var() {
        int map2var[][] = new int[2][2];

        System.out.println("Mapa de Karnough de 2 Variables");
        System.out.println("-------------------------------");
        System.out.println("Ingresa las entradas (0 o 1): ");

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print("Entrada A" + i + " B" + j + ": ");
                map2var[i][j] = sc.nextInt();
            }
        }

        System.out.println("\nEl mapa de Karnough es: \n");

        // Encabezado
        System.out.println("        B0   B1");
        System.out.println("      -------------");

        // Filas con A
        for (int i = 0; i < 2; i++) {
            System.out.print(" A" + i + " |   ");
            for (int j = 0; j < 2; j++) {
                System.out.print(map2var[i][j] + "   ");
            }
            System.out.println();
        }

        return map2var;
    }

    public String simplificar2Var(int[][] map) {

        List<String> terminos = new ArrayList<>();

        // Caso especial: todo 1 → función = 1
        if (map[0][0] == 1 && map[0][1] == 1 &&
            map[1][0] == 1 && map[1][1] == 1) {
            return "1";
        }

        // Filas completas
        if (map[0][0] == 1 && map[0][1] == 1) terminos.add("A'");
        if (map[1][0] == 1 && map[1][1] == 1) terminos.add("A");

        // Columnas completas
        if (map[0][0] == 1 && map[1][0] == 1) terminos.add("B'");
        if (map[0][1] == 1 && map[1][1] == 1) terminos.add("B");

        // Si no hay grupos → minterminos individuales
        if (terminos.isEmpty()) {
            if (map[0][0] == 1) terminos.add("A'B'");
            if (map[0][1] == 1) terminos.add("A'B");
            if (map[1][0] == 1) terminos.add("AB'");
            if (map[1][1] == 1) terminos.add("AB");
        }

        return String.join(" + ", terminos);
    }
    public int [][] mapas3Var() {
    int map3var[][] = new int[2][4];

    System.out.println("Mapa de Karnough de 3 Variables");
    System.out.println("-------------------------------");
    System.out.println("Ingresa las entradas (0 o 1): ");
    System.out.println("Nota: Llenalos en orden horizontal");

    for (int i = 0; i < 2; i++) {
        for (int j = 0; j < 4; j++) {
            System.out.print("Entrada A" + i + " BC" + j + ": ");
            map3var[i][j] = sc.nextInt();
        }
    }

    System.out.println("\nEl mapa de Karnough es: \n");

    // Orden Gray para B C → 00, 01, 11, 10
    int[] gray = {0, 1, 3, 2};

    System.out.println("          BC0  BC1  BC3  BC2");
    System.out.println("        ---------------------");

    for (int i = 0; i < 2; i++) {
        System.out.print(" A" + i + " |   ");
        for (int j = 0; j < 4; j++) {
            System.out.print(map3var[i][j] + "   "); 
        }
        System.out.println();
    }

    return map3var;
}
    public String simplificacionMap3Var(int [][] map3var) {
        // Matriz auxiliar para marcar los '1' que ya están cubiertos por un grupo
        boolean[][] cubiertos = new boolean[2][4];
        Set<String> terminos = new LinkedHashSet<>();

        //  Caso especial: todo 1
        boolean todo1 = true;
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 4; j++) {
                if (map3var[i][j] == 0) {
                    todo1 = false;
                    break;
                }
            }
        }
        if (todo1) return "1";

        // 1. Grupos de 4 Horizontales (Filas completas) -> Simplifican a A' o A
        if (map3var[0][0] == 1 && map3var[0][1] == 1 && map3var[0][2] == 1 && map3var[0][3] == 1) {
            terminos.add("A'"); 
            for (int j = 0; j < 4; j++) cubiertos[0][j] = true; //Decimos que toda la fila esta cubierta Fila 0 Cubierta
        }
        if (map3var[1][0] == 1 && map3var[1][1] == 1 && map3var[1][2] == 1 && map3var[1][3] == 1) {
            terminos.add("A");
            for (int j = 0; j < 4; j++) cubiertos[1][j] = true; //Fila 1 cubierta
        }

        // 2. Grupos de 4 Verticales (Columnas Gray) -> Simplifican a B', B, C, o C'
        // Columna 00 y 01 (B')
        if (map3var[0][0] == 1 && map3var[1][0] == 1 && map3var[0][1] == 1 && map3var[1][1] == 1) {
            if (!cubiertos[0][0] || !cubiertos[1][0] || !cubiertos[0][1] || !cubiertos[1][1]) { //Verifico si ya fueron cubiertos antes
                terminos.add("B'");
                cubiertos[0][0] = cubiertos[1][0] = cubiertos[0][1] = cubiertos[1][1] = true; //Marco al cuadro como cubierto
            }
        }
        // Columna 11 y 10 (B)
        if (map3var[0][2] == 1 && map3var[1][2] == 1 && map3var[0][3] == 1 && map3var[1][3] == 1) { 
             if (!cubiertos[0][2] || !cubiertos[1][2] || !cubiertos[0][3] || !cubiertos[1][3]) { //Verifico si ya fueron cubiertos antes
                terminos.add("B");
                cubiertos[0][2] = cubiertos[1][2] = cubiertos[0][3] = cubiertos[1][3] = true; //Marco al cuadro como cubierto
            }
        }
        // Columna 01 y 11 (C)
        if (map3var[0][1] == 1 && map3var[1][1] == 1 && map3var[0][2] == 1 && map3var[1][2] == 1) {
             if (!cubiertos[0][1] || !cubiertos[1][1] || !cubiertos[0][2] || !cubiertos[1][2]) { //Verifico si ya fueron cubiertos antes
                terminos.add("C");
                cubiertos[0][1] = cubiertos[1][1] = cubiertos[0][2] = cubiertos[1][2] = true; //Marco al cuadro como cubierto
            }
        }
        // Columna 00 y 10 (C'), obtenido por la envoltura
        if (map3var[0][0] == 1 && map3var[1][0] == 1 && map3var[0][3] == 1 && map3var[1][3] == 1) {
             if (!cubiertos[0][0] || !cubiertos[1][0] || !cubiertos[0][3] || !cubiertos[1][3]) { //Verifico si ya fueron cubiertos antes
                terminos.add("C'");
                cubiertos[0][0] = cubiertos[1][0] = cubiertos[0][3] = cubiertos[1][3] = true; //Marco al cuadro como cubierto
            }
        }

        // --- Búsqueda de Implicantes Primos de 2 (Pares) ---
        // Solo incluimos pares si cubren al menos un '1' no cubierto (esencial o no esencial).
        
        // Recorrido Horizontal (00-01, 01-11, 11-10, 10-00 (envoltura))
        for (int i = 0; i < 2; i++) { // Para cada iteracion, si i=0 es A', si i=1 es A
            String prefijo = (i == 0) ? "A'" : "A";
            
            // Pares internos
            if (map3var[i][0] == 1 && map3var[i][1] == 1 && (!cubiertos[i][0] || !cubiertos[i][1])) { //Verifico si estan juntos y si no han sido cubiertos
                terminos.add(prefijo + "B'"); // 00 y 01 -> A B'
                cubiertos[i][0] = cubiertos[i][1] = true;
            }
            if (map3var[i][1] == 1 && map3var[i][2] == 1 && (!cubiertos[i][1] || !cubiertos[i][2])) { //Verifico si estan juntos y si no han sido cubiertos
                terminos.add(prefijo + "C"); // 01 y 11 -> A C
                cubiertos[i][1] = cubiertos[i][2] = true;
            }
            if (map3var[i][2] == 1 && map3var[i][3] == 1 && (!cubiertos[i][2] || !cubiertos[i][3])) { //Verifico si estan juntos y si no han sido cubiertos
                terminos.add(prefijo + "B"); // 11 y 10 -> A B
                cubiertos[i][2] = cubiertos[i][3] = true;
            }
            // Par de envoltura (00 y 10)
            if (map3var[i][3] == 1 && map3var[i][0] == 1 && (!cubiertos[i][3] || !cubiertos[i][0])) { //Verifico si estan juntos y si no han sido cubiertos
                terminos.add(prefijo + "C'"); // 10 y 00 -> A C'
                cubiertos[i][3] = cubiertos[i][0] = true;
            }
        }

        // Recorrido Vertical (A y A') columnas de dos en dos 
        for (int j = 0; j < 4; j++) { // Columna j (00, 01, 11, 10)
            if (map3var[0][j] == 1 && map3var[1][j] == 1 && (!cubiertos[0][j] || !cubiertos[1][j])) {
                // Si la columna j está activa en ambas filas (A y A'), y no está cubierto:
                String sufijo;
                if (j == 0) sufijo = "B'C'"; // 00
                else if (j == 1) sufijo = "B'C"; // 01
                else if (j == 2) sufijo = "BC"; // 11
                else sufijo = "BC'"; // 10
                
                terminos.add(sufijo);
                cubiertos[0][j] = cubiertos[1][j] = true;
            }
        }

        // --- Minterminos individuales (Grupos de 1) ---
        // Solo se añaden si NO están cubiertos por ningún grupo de 2 o 4
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 4; j++) {
                if (map3var[i][j] == 1 && !cubiertos[i][j]) {
                    String A = (i == 0) ? "A'" : "A";
                    String BC;
                    if (j == 0) BC = "B'C'"; // 00
                    else if (j == 1) BC = "B'C"; // 01
                    else if (j == 2) BC = "BC"; // 11
                    else BC = "BC'"; // 10
                    
                    terminos.add(A + BC);
                    // No es necesario marcar cubiertos[i][j] = true, ya es el último paso.
                }
            }
        }

        return String.join(" + ", terminos);
    }
    
    public static void main(String[] args) {
        mapasKar obj = new mapasKar();
        obj.defMapa();
    }
}
