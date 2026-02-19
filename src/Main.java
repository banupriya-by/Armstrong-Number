import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter number : ");
        int n = scanner.nextInt();

        String str = String.valueOf(n);
        int lenth = str.length();
        int sum = 0;
        double num;
        for (int i = 0; i < lenth; i++) {
            num = 0;
            num = n % 10;
            num = Math.pow(num, lenth);
            sum += num;
            n /= 10;
        }

        if (sum == Integer.parseInt(str)) {
            System.out.println("True");
        } else {
            System.out.println("False");
        }
    }
}