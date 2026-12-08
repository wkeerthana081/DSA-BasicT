import java.util.Scanner;
public class PowerOfTwo1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        int power = 1;
        while (power < n) {
            power = power * 2;
        }
        if (power == n) {
            System.out.println("Power of 2");
        } else {
            System.out.println("Not a power of 2");
        }
        sc.close();
    }
}