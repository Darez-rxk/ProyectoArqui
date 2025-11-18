/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package epn.arquitectura.proyectoarquitectura;

/**
 *
 * @author thomas
 */

import javax.swing.JOptionPane;

public class ProyectoArquitectura {

    public static void main(String[] args) {
        // Instancias de las clases de lógica
        mapasKar mapas = new mapasKar();
        convOct conversorBases = new convOct();
        // convertirDecimal es estática, no necesita instancia
        Ca2 complementoA2 = new Ca2();

        boolean salir = false;

        while (!salir) {
            try {
                String menu = "--- MENU PROYECTO ARQUITECTURA ---\n"
                        + "1. Mapas de Karnaugh (Simplificación)\n"
                        + "2. Conversión Decimal -> Bin/Oct/Hex\n"
                        + "3. Conversión Bases -> Decimal\n"
                        + "4. Complemento a 2 (Representación)\n"
                        + "5. Salir\n\n"
                        + "Seleccione una opción:";

                String input = JOptionPane.showInputDialog(null, menu, "Menú Principal", JOptionPane.QUESTION_MESSAGE);
                
                if (input == null) break; // Si da clic en cancelar
                
                int opcion = Integer.parseInt(input);

                switch (opcion) {
                    case 1: // Mapas de Karnaugh
                        gestionarMapas(mapas);
                        break;
                    case 2: // Decimal -> Bases
                        gestionarDecimalABases(conversorBases);
                        break;
                    case 3: // Bases -> Decimal
                        gestionarBasesADecimal();
                        break;
                    case 4: // Complemento a 2
                        gestionarCa2(complementoA2);
                        break;
                    case 5: // Salir
                        salir = true;
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Opción no válida");
                }

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: Debes ingresar un número entero.");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Ha ocurrido un error: " + e.getMessage());
            }
        }
    }

    // --- MÉTODOS AUXILIARES PARA LA GESTIÓN DE CADA MÓDULO ---

    private static void gestionarMapas(mapasKar mapas) {
        String[] opciones = {"2 Variables", "3 Variables"};
        int seleccion = JOptionPane.showOptionDialog(null, "¿Con cuántas variables trabajas?", "Mapas de Karnaugh",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, opciones, opciones[0]);

        if (seleccion == 0) { // 2 Variables
            int[][] mapa = new int[2][2];
            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 2; j++) {
                    String val = JOptionPane.showInputDialog("Ingrese valor (0 o 1) para A=" + i + ", B=" + j);
                    mapa[i][j] = Integer.parseInt(val);
                }
            }
            String resultado = mapas.simplificar2Var(mapa);
            JOptionPane.showMessageDialog(null, "Función simplificada (2 Var): " + resultado);

        } else if (seleccion == 1) { // 3 Variables
            int[][] mapa = new int[2][4];
            JOptionPane.showMessageDialog(null, "Llenado de mapa 3 Variables.\nOrden Horizontal (Columnas 0, 1, 2, 3).");
            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 4; j++) {
                    String val = JOptionPane.showInputDialog("Ingrese valor (0 o 1) para Fila A=" + i + ", Columna=" + j);
                    mapa[i][j] = Integer.parseInt(val);
                }
            }
            String resultado = mapas.simplificacionMap3Var(mapa);
            JOptionPane.showMessageDialog(null, "Función simplificada (3 Var): " + resultado);
        }
    }

    private static void gestionarDecimalABases(convOct conversor) {
        String inputNum = JOptionPane.showInputDialog("Ingrese el número Decimal:");
        if (inputNum == null) return;
        int numero = Integer.parseInt(inputNum);

        String menuBases = "Seleccione conversión:\n1. Octal\n2. Binario\n3. Hexadecimal\n4. Todas";
        int choice = Integer.parseInt(JOptionPane.showInputDialog(menuBases));
        
        StringBuilder sb = new StringBuilder();
        
        if (choice == 1 || choice == 4) {
            sb.append("Octal: ").append(conversor.convOctal(numero)).append("\n");
        }
        if (choice == 2 || choice == 4) {
            sb.append("Binario: ").append(conversor.convBinario(numero)).append("\n");
        }
        if (choice == 3 || choice == 4) {
            sb.append("Hexadecimal: ").append(conversor.convHex(numero)).append("\n");
        }
        
        JOptionPane.showMessageDialog(null, sb.toString());
    }

    private static void gestionarBasesADecimal() {
        String[] bases = {"Binario (Base 2)", "Octal (Base 8)", "Hexadecimal (Base 16)"};
        int seleccion = JOptionPane.showOptionDialog(null, "Seleccione la base de origen:", "Conversión a Decimal",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, bases, bases[0]);

        if (seleccion == -1) return;

        int base = 0;
        if (seleccion == 0) base = 2;
        else if (seleccion == 1) base = 8;
        else if (seleccion == 2) base = 16;

        String numeroStr = JOptionPane.showInputDialog("Ingrese el número en base " + base + ":");
        if (numeroStr != null && !numeroStr.isEmpty()) {
            // Llamada estática a la clase convertirDecimal
            // Nota: Asegúrate de importar el paquete si está en 'DECIMAL' o eliminar el 'package DECIMAL' de esa clase
            int resultado = convertirDecimal.convertirADecimal(numeroStr, base);
            JOptionPane.showMessageDialog(null, "El número " + numeroStr + " (Base " + base + ") en Decimal es: " + resultado);
        }
    }

    private static void gestionarCa2(Ca2 ca2) {
        String bitsStr = JOptionPane.showInputDialog("Ingrese la cantidad de bits (4, 8, 16, 32, 64):");
        if (bitsStr == null) return;
        int bits = Integer.parseInt(bitsStr);

        if (ca2.validarBits(bits)) {
            String numStr = JOptionPane.showInputDialog("Ingrese el número decimal a representar:");
            int decimal = Integer.parseInt(numStr);
            
            String resultado = ca2.obtenerRepresentacion(decimal, bits);
            JOptionPane.showMessageDialog(null, "Representación en Complemento a 2 (" + bits + " bits):\n" + resultado);
        } else {
            JOptionPane.showMessageDialog(null, "Cantidad de bits no válida. Solo se permite 4, 8, 16, 32, 64.");
        }
    }
}