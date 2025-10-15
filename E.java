import java.util.Scanner;

public class E {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nechta element kiritasiz: ");
        int n = scanner.nextInt();
        if(n == 0){
            System.out.println("Massiv bo'sh");
            return;
        }
        int[] arr = new int[n];

        for(int i = 0; i < n; ++ i) arr[i] = scanner.nextInt();

        int mx = arr[0], mn = arr[0];

        for(int i = 1; i < n; ++ i){
            if(mx < arr[i]) mx = arr[i];
            if(mn > arr[i]) mn = arr[i];
        }

        System.out.println("Minimal: " + mn + ", Maximal: " + mx);
    }
}
