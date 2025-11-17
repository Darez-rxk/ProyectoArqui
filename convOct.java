
import java.util.Scanner;

public class convOct {
    int numeroOctal ; 
    int numeroDecimal ;
    int numeroBinario ;
    public void convHex(int numeroDecimal, String numeroHexa) {
        
        String lib []= {"0","1","2","3","4","5","6","7","8","9","A","B","C","D","E","F"};
        while (numeroDecimal != 0) {
            int lastDigit = numeroDecimal % 16;
            numeroHexa = lib[lastDigit] + numeroHexa;
            numeroDecimal /= 16;
        }
        System.out.println("Equivalente Hexadecimal: " + numeroHexa);

    }
    public void convBinario(int numeroDecimal, int numeroBinario) {
        int potencia = 0;

        while (numeroDecimal != 0) {
            int lastDigit = numeroDecimal % 2;
            numeroBinario += lastDigit * Math.pow(10, potencia);
            numeroDecimal /= 2;
            potencia++;
        }

        System.out.println("Equivalente Binario: " + numeroBinario);
    }
    public void convOctal(int numeroDecimal, int numeroOctal) {
    int potencia = 0;

        while (numeroDecimal != 0) {
            int lastDigit = numeroDecimal % 8;
            numeroOctal += lastDigit * Math.pow(10, potencia);
            numeroDecimal /= 8;
            potencia++;
        }

        System.out.println("Equivalente Octal: " + numeroOctal);
    }
    public static void main(String[] args) {
        convOct obj = new convOct();
        System.out.println("Conversiones de Decimal a Octal, Binario y Hexadecimal");
        System.out.println ("-----------------------------------------------");
        System.out.println("Ingresa tu numero Decimal:");
         Scanner sc = new Scanner(System.in);
        int numeroDecimal = sc.nextInt();
       // sc.close(); 
        System.out.println(
        "A que deseas Convertirlo?"
        + "\n1. Octal"
        + "\n2. Binario"
        + "\n3. Hexadecimal"
        + "\n4. Todas las conversiones"
        + "\nElige una Opcion:"
             );
     
        Scanner sc1 = new Scanner(System.in);
        int choice = sc1.nextInt();
      //  sc.close(); 
        switch (choice) {
            case 1:
                obj.convOctal(numeroDecimal, obj.numeroOctal);
                break;
                case 2:
                obj.convBinario(numeroDecimal, obj.numeroBinario);
                break;
                case 3:
                obj.convHex(numeroDecimal, "");
                break;
                case 4:
                obj.convOctal(numeroDecimal, obj.numeroOctal);
                obj.convBinario(numeroDecimal, obj.numeroBinario);
                obj.convHex(numeroDecimal, "");
                break;
            default:
                throw new AssertionError();
        }
    }
}
