import java.util.Scanner;
public class t5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter num:");
        int n = sc.nextInt();
        int sum = 0;
        for(int i = 0; i<=n;i++){
            sum = sum + i;
            System.out.println("Sum:" + sum);
        }
    }
}
