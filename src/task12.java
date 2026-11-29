import java.util.Scanner;

public class task12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] parts = sc.nextLine().trim().split("\\s+");
        double a = Double.parseDouble(parts[0]);
        char op = parts[1].charAt(0);
        double b = Double.parseDouble(parts[2]);
        double result;

        switch (op) {
            case '+': result = a + b; break;
            case '-': result = a - b; break;
            case '*': result = a * b; break;
            case '/':
                if (b == 0) {
                    System.out.println("Division by zero");
                    return;
                }
                result = a / b;
                break;
            default:
                System.out.println("Unknown operator");
                return;
        }

        if (result == (long) result) {
            System.out.println((long) result);
        } else {
            System.out.println(result);
        }
    }
}
