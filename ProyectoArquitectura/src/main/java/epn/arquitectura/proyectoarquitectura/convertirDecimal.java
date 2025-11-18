package epn.arquitectura.proyectoarquitectura;

public class convertirDecimal {
    
    public static int convertirADecimal(String numero, int base) {
        int decimal = 0;
        int potencia = 1;

        for (int i = numero.length() - 1; i >= 0; i--) {
            char c = numero.charAt(i);
            int valor;

            if (Character.isDigit(c)) {
                valor = c - '0';
            } else {
                valor = Character.toUpperCase(c) - 'A' + 10;
            }

            decimal += valor * potencia;
            potencia *= base;   
        }

        return decimal;
    }
}