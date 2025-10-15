import java.util.Scanner;

public class A {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Massiv olchamini kiriting: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];

        for(int i = 0; i < n; ++ i) arr[i] = scanner.nextInt();

        int mx1 = -1, mx2 = -1;

        if(n > 0) mx1 = arr[0];

        for(int i = 1; i < n; ++ i){
            if(mx1 < arr[i]){
                mx2 = mx1;
                mx1 = arr[i];
            }
            else if(mx2 < arr[i] && arr[i] != mx1) mx2 = arr[i];
        }
        if(mx2 == -1) System.out.println("Ikkinchi max element yo'q");
        else System.out.println("Ikkinchi max element: " + mx2);
    }
}
