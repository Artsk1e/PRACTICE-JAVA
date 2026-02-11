import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args){

        try (Scanner scn = new Scanner(System.in)) {
            double num1;
            double num2;
            
            
            System.out.println("Welcome to Simple Calculator!");
            System.out.println("Enter Your First Number: ");
            if (!scn.hasNextDouble()){
                System.out.println("Error: That's not a valid number.");
            }
            num1 = (int) scn.nextDouble();
            
            System.out.println("Enter Your Second Number: ");
            if (!scn.hasNextDouble()){
                System.out.println("Error: That's not a valid number.");
            }
            num2 = (int) scn.nextDouble();
            
            System.out.println("Enter Your Operator (+, -, *, /): ");
            char operator = scn.next().charAt(0);
            
            switch (operator){
                case '+' ->  {
                    double sum = num1 + num2;
                    System.out.println("The sum is: " + sum);
                }
                case '-' ->  {
                    double difference = num1 - num2;
                    System.out.println("The difference is: " + difference);
                }
                case '*' ->  {
                    double product = num1 * num2;
                    System.out.println("The product is: " + product);
                }
                case '/' ->  {
                    if (num2 != 0) {
                        double quotient = num1 / num2;
                        double remainder = num1 % num2;
                        System.out.println("The quotient is: " + quotient);
                        System.out.println("The remainder is: " + remainder);
                    }
                    else {
                        System.out.println("Error!");
                    }
                }
                
                default -> System.out.println("Error!");
            }
        }
        }
        
    }