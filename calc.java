import java.util.*;
public class calc {
    public static void main(String[] args) {
    Scanner no=new Scanner(System.in);
    int num1=no.nextInt();
    int num2=no.nextInt();
    char c= no.next().charAt(0);
    int result;
    switch(c){
       case '+':
                result = num1+num2;
                System.out.println("Result: " + result);
                break;

        case '-':
                result = num1 - num2;
                System.out.println("Result: " + result);
                break;

        case '*':
                result = num1 * num2;
                System.out.println("Result: " + result);
                break;

        case '/':
                    result = num1 / num2;
                    System.out.println("Result: " + result);
                break;

        default:
                System.out.println("Invalid operator!");
        }

        no.close();
    }}

