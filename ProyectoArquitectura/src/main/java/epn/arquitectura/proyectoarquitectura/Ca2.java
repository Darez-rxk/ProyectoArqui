package epn.arquitectura.proyectoarquitectura;

public class Ca2 {
    private int cantidadbits;
    
    public boolean validarBits(int cbits){
        if (cbits == 4 || cbits == 8 || cbits == 16 || cbits == 32 || cbits == 64){
            this.cantidadbits = cbits;
            return true;
        } else {
            return false;
        }
    }
    
    public String obtenerRepresentacion(int decimal, int bits) {
        this.cantidadbits = bits;
        
        // Validamos rango usando Math.pow
        double max = Math.pow(2, cantidadbits - 1) - 1;
        double min = -Math.pow(2, cantidadbits - 1);

        if (decimal > max || decimal < min) {
            return "Error: El número no cabe en " + bits + " bits (Overflow)";
        }

        return convertirCa2(decimal);
    }
    
    private String convertirABinario(int d){
        if (d == 0) return String.format("%" + cantidadbits + "s", "0").replace(' ', '0');
        
        String resultado = "";
        int temp = d;
        
        while (temp > 0) {
            resultado = (temp % 2) + resultado;
            temp /= 2;
        }
            
        // Rellenar con ceros a la izquierda (Padding)
        while (resultado.length() < cantidadbits){
            resultado = "0" + resultado;
        }
            
        return resultado;
    }
    
    private String convertirCa2(int decimal){
       if (decimal >= 0){
           return convertirABinario(decimal);
       } else {
           // Lógica para negativos:
           // 1. Convertimos el positivo a binario
           int positivo = decimal * -1;
           String binario = convertirABinario(positivo);
           
           // 2. Invertir bits (Complemento a 1)
           StringBuilder ca1 = new StringBuilder();
           for (char bit : binario.toCharArray()) {
               ca1.append((bit == '0') ? '1' : '0');
           }
           
           // 3. Sumar 1 (Complemento a 2)
           String ca2 = "";
           int acarreo = 1;
           for (int i = ca1.length() - 1; i >= 0; i--) {
               int bit = ca1.charAt(i) - '0';
               int suma = bit + acarreo;
               if (suma == 2) { // 1 + 1 = 0 y llevo 1
                   ca2 = "0" + ca2;
                   acarreo = 1;
               } else { // 1 + 0 = 1 ó 0 + 0 = 0
                   ca2 = suma + ca2;
                   acarreo = 0;
               }
           }
           return ca2;
       }
    }
}