import java.util.Scanner;

public class Calculator2{

    // 1. Plus karne ka function
    public static double add(double a, double b) {
        return a + b;
    }

    // 2. Minus karne ka function
    public static double subtract(double a, double b) {
        return a - b;
    }

    // 3. Multiply karne ka function
    public static double multiply(double a, double b) {
        return a * b;
    }

    // 4. Divide karne ka function
    public static double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error! Zero se divide nahi kar sakte.");
            return Double.NaN; // NaN matlab Not a Number
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean chaluRakho = true;
        
        while (chaluRakho) {
            System.out.println("\n=== MY ADVANCED CALCULATOR ===");
            System.out.print("Pehla number daalein: ");
            double num1 = sc.nextDouble();
            
            System.out.print("Dusra number daalein: ");
            double num2 = sc.nextDouble();
            
            System.out.println("Operation chunein (+, -, *, /) ya band karne ke liye 'E' daalein: ");
            char operator = sc.next().charAt(0);
            
            if (operator == 'E' || operator == 'e') {
                chaluRakho = false;
                System.out.println("Calculator band ho raha hai. Bye!");
                break;
            }
            
            double result = 0;
            boolean valid = true;
            
            // Yahan hum upar banaye gaye functions ko call kar rahe hain
            switch (operator) {
                case '+':
                    result = add(num1, num2);
                    break;
                case '-':
                    result = subtract(num1, num2);
                    break;
                case '*':
                    result = multiply(num1, num2);
                    break;
                case '/':
                    result = divide(num1, num2);
                    if (Double.isNaN(result)) {
                        valid = false;
                    }
                    break;
                default:
                    System.out.println("Galat operator chuna hai!");
                    valid = false;
            }
            
            if (valid) {
                System.out.println("Aapka Answer hai: " + result);
            }
        }
        
        sc.close();
    }
}
