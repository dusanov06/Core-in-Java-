import java.util.HashSet;
import java.util.Scanner;

public class D {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nechta element kiritasiz: ");
        int n = scanner.nextInt();

        HashSet<Integer> set = new HashSet<>();

        for(int i = 0; i < n; ++ i){
            set.add(scanner.nextInt());
        }

        System.out.println(set);
    }
}
