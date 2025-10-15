import java.util.Scanner;

public class B {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Massiv o'lchamini kiriting: ");
        int n = scanner.nextInt();

        int[] arr = new int[n];

        for(int i = 0; i < n; ++ i) arr[i] = scanner.nextInt();

        int sum = 0;
        for(int i :arr) sum += i;

        System.out.println("Sum: " + sum);

        scanner.close();
    }
}
