package epn.arquitectura.proyectoarquitectura;


public class convOct {

    public String convHex(int numeroDecimal) {
        String numeroHexa = "";
        String lib []= {"0","1","2","3","4","5","6","7","8","9","A","B","C","D","E","F"};
        
        if (numeroDecimal == 0) return "0";

        while (numeroDecimal != 0) {
            int lastDigit = numeroDecimal % 16;
            numeroHexa = lib[lastDigit] + numeroHexa;
            numeroDecimal /= 16;
        }
        return numeroHexa;
    }

    public int convBinario(int numeroDecimal) {
        int numeroBinario = 0;
        int potencia = 0;

        while (numeroDecimal != 0) {
            int lastDigit = numeroDecimal % 2;
            numeroBinario += lastDigit * Math.pow(10, potencia);
            numeroDecimal /= 2;
            potencia++;
        }
        return numeroBinario;
    }

    public int convOctal(int numeroDecimal) {
        int numeroOctal = 0;
        int potencia = 0;

        while (numeroDecimal != 0) {
            int lastDigit = numeroDecimal % 8;
            numeroOctal += lastDigit * Math.pow(10, potencia);
            numeroDecimal /= 8;
            potencia++;
        }
        return numeroOctal;
    }
}