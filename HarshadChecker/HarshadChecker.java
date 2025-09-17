import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class HarshadChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();
        int num;

        do {
            System.out.print("Enter number (0 to stop): ");
            num = scanner.nextInt();
            if (num != 0) {
                numbers.add(num);
            }
        }

        while (num != 0);

        if (numbers.isEmpty()) {
            System.out.println("No numbers are entered except 0 ");
            scanner.close();
            return;
        }

        ArrayList<Integer> twoDigitsNumbers = new ArrayList<>();
        for (int n : numbers) {
            if (n >= 10 && n <= 99) {
                twoDigitsNumbers.add(n);
            }
        }

        if (twoDigitsNumbers.isEmpty()) {
            System.out.println(0);
            scanner.close();
            return;
        }

        int maxTwoDigit = Collections.max(twoDigitsNumbers);

        int count = 0;
        for (int n : numbers) {
            if (n == maxTwoDigit)
                count++;
        }

        int tens = maxTwoDigit / 10;
        int units = maxTwoDigit % 10;
        int sumDigits = tens + units;
        boolean isHarshad = (maxTwoDigit % sumDigits == 0);

        System.out.println(count);
        System.out.println(maxTwoDigit + " is " + (isHarshad ? "Harshed" : "not Harshed"));

        scanner.close();
    }
}