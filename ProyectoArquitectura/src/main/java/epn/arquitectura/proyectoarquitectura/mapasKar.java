package epn.arquitectura.proyectoarquitectura;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class mapasKar {

    // Lógica para simplificar mapas de 2 variables
    // Recibe una matriz int[2][2] y retorna el String de la función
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

    // Lógica para simplificar mapas de 3 variables
    // Recibe una matriz int[2][4] y retorna el String de la función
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
            for (int j = 0; j < 4; j++) cubiertos[0][j] = true; 
        }
        if (map3var[1][0] == 1 && map3var[1][1] == 1 && map3var[1][2] == 1 && map3var[1][3] == 1) {
            terminos.add("A");
            for (int j = 0; j < 4; j++) cubiertos[1][j] = true; 
        }

        // 2. Grupos de 4 Verticales (Columnas Gray) -> Simplifican a B', B, C, o C'
        // Columna 00 y 01 (B')
        if (map3var[0][0] == 1 && map3var[1][0] == 1 && map3var[0][1] == 1 && map3var[1][1] == 1) {
            if (!cubiertos[0][0] || !cubiertos[1][0] || !cubiertos[0][1] || !cubiertos[1][1]) { 
                terminos.add("B'");
                cubiertos[0][0] = cubiertos[1][0] = cubiertos[0][1] = cubiertos[1][1] = true; 
            }
        }
        // Columna 11 y 10 (B)
        if (map3var[0][2] == 1 && map3var[1][2] == 1 && map3var[0][3] == 1 && map3var[1][3] == 1) { 
             if (!cubiertos[0][2] || !cubiertos[1][2] || !cubiertos[0][3] || !cubiertos[1][3]) { 
                terminos.add("B");
                cubiertos[0][2] = cubiertos[1][2] = cubiertos[0][3] = cubiertos[1][3] = true; 
            }
        }
        // Columna 01 y 11 (C)
        if (map3var[0][1] == 1 && map3var[1][1] == 1 && map3var[0][2] == 1 && map3var[1][2] == 1) {
             if (!cubiertos[0][1] || !cubiertos[1][1] || !cubiertos[0][2] || !cubiertos[1][2]) { 
                terminos.add("C");
                cubiertos[0][1] = cubiertos[1][1] = cubiertos[0][2] = cubiertos[1][2] = true; 
            }
        }
        // Columna 00 y 10 (C'), obtenido por la envoltura
        if (map3var[0][0] == 1 && map3var[1][0] == 1 && map3var[0][3] == 1 && map3var[1][3] == 1) {
             if (!cubiertos[0][0] || !cubiertos[1][0] || !cubiertos[0][3] || !cubiertos[1][3]) { 
                terminos.add("C'");
                cubiertos[0][0] = cubiertos[1][0] = cubiertos[0][3] = cubiertos[1][3] = true; 
            }
        }

        // --- Búsqueda de Implicantes Primos de 2 (Pares) ---
        
        // Recorrido Horizontal (00-01, 01-11, 11-10, 10-00 (envoltura))
        for (int i = 0; i < 2; i++) { 
            String prefijo = (i == 0) ? "A'" : "A";
             
            // Pares internos
            if (map3var[i][0] == 1 && map3var[i][1] == 1 && (!cubiertos[i][0] || !cubiertos[i][1])) { 
                terminos.add(prefijo + "B'"); // 00 y 01 -> A B'
                cubiertos[i][0] = cubiertos[i][1] = true;
            }
            if (map3var[i][1] == 1 && map3var[i][2] == 1 && (!cubiertos[i][1] || !cubiertos[i][2])) { 
                terminos.add(prefijo + "C"); // 01 y 11 -> A C
                cubiertos[i][1] = cubiertos[i][2] = true;
            }
            if (map3var[i][2] == 1 && map3var[i][3] == 1 && (!cubiertos[i][2] || !cubiertos[i][3])) { 
                terminos.add(prefijo + "B"); // 11 y 10 -> A B
                cubiertos[i][2] = cubiertos[i][3] = true;
            }
            // Par de envoltura (00 y 10)
            if (map3var[i][3] == 1 && map3var[i][0] == 1 && (!cubiertos[i][3] || !cubiertos[i][0])) { 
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
                }
            }
        }

        return String.join(" + ", terminos);
    }
}