import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int a = scanner.nextInt();
        int b = scanner.nextInt();

        Random random = new Random(a + b);

        int sum = 0;

        for (int i = 0; i < n; i++) {
            int value = random.nextInt(b - a + 1) + a;
            sum += value;
        }

        System.out.println(sum);
    }
}
