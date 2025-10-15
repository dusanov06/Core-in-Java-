import java.util.Scanner;

public class C {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Massiv olchamini kiriting: ");
        int n = scanner.nextInt();

        int[] arr = new int[n];

        for(int i = 0; i < n; ++ i) arr[i] = scanner.nextInt();

        boolean ok = true;

        for(int i = 1; i < n; ++ i){
            if(arr[i-1] > arr[i]){
                ok = false;
                break;
            }
        }
        System.out.println(ok);
    }
}
