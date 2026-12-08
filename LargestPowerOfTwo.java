import java.util.Scanner;
public class LargestPowerOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();

        int power = 1;

        while (power * 2 <= n) {
            power = power * 2;
        }

        System.out.println("Largest power of 2: " + power);
    }
}