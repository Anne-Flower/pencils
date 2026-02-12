import java.util.*;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int A = scanner.nextInt();
        int B = scanner.nextInt();
        int N = scanner.nextInt();
        int K = scanner.nextInt();

        int bestSeed = -1;
        int bestMax = K;

        for (int i = A; i <= B; i++) {

            Random random = new Random(i);
            int maxForOneSeed = 0;

            for (int j = 0; j < N; j++) {
                int value = random.nextInt(K);
                if (value > maxForOneSeed) {
                    maxForOneSeed = value;
                }
            }

            if (maxForOneSeed < bestMax) {
                bestMax = maxForOneSeed;
                bestSeed = i;
            }

        }
        System.out.println(bestSeed);
        System.out.println(bestMax);


    }
}