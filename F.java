import java.util.Objects;
import java.util.Scanner;

public class F {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bo'yi: ");
        String hh = scanner.nextLine();
        System.out.println("Eni: ");
        String  ww = scanner.nextLine();

        if(hh.charAt(0) == '-' || ww.charAt(0) == '-' || hh.equals("0") || ww.equals("0")){
            System.out.println("Xato: uzunlik va kenglik musbat sonlar boʻlishi kerak");
            return;
        }

        if(hh.contains(".") || ww.contains(".")){
            Double heigh = Double.parseDouble(hh);
            Double weigh = Double.parseDouble(ww);
            System.out.printf("Maydoni: %.2f", heigh*weigh);
        }
        else {
            Integer heigh = Integer.parseInt(hh);
            Integer weigh = Integer.parseInt(ww);
            System.out.println("Maydoni: " + heigh*weigh);
        }

    }
}
