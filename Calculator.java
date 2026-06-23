import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean chaluRakho = true;
        
        while (chaluRakho) {
            System.out.println("\n=== MY CALCULATOR ===");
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
            
            switch (operator) {
                case '+':
                    result = num1 + num2;
                    break;
                case '-':
                    result = num1 - num2;
                    break;
                case '*':
                    result = num1 * num2;
                    break;
                case '/':
                    if (num2 != 0) {
                        result = num1 / num2;
                    } else {
                        System.out.println("Error! Zero se divide nahi kar sakte.");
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