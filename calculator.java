import java.util.Scanner;
public class calculator {
    public static void main(String[] args) {
        // to make a calculator
        Scanner input = new Scanner(System.in);

        System.out.println("Enter First Number: ");
        double num1 = input.nextDouble();

        System.out.println("Enter Symbol");
        char symbol = input.next().charAt(0);

        System.out.println("Enter Second Number: ");
        double num2 = input.nextDouble();

        double result = 0;
       
        switch(symbol){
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
                if(num2 != 0){
                result = num1 / num2;
                }
                else
                    System.out.println("not divisible");
                break;

            case '%':
                result = num1 % num2;
                break;
            default :
                System.out.println("invalid operators");
        }
        System.out.println("result: \n" +  result);
        input.close();
    }
}