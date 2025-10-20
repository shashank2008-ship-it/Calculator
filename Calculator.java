import java.util.Scanner;
public class Calculator{
public static void main(String[] args){
Scanner scanner=new Scanner(System.in);
System.out.println("Enter a value");
double a=scanner.nextDouble();
System.out.println("Enter b value");
double b=scanner.nextDouble();
 System.out.print("Enter an operator (+, -, *, /): ");
        char operator = scanner.next().charAt(0);
scanner.close();
switch(operator){
case '+':System.out.println("Sum "+(a+b));
             break;
case '-':System.out.println("Difference " +(a-b));
              break;
case '*':System.out.println("Multiplication " +(a*b));
         break;
case '/':if(b!=0){
         System.out.println("Division " +(a/b));
    }else{
         System.out.println("Error:Cannot divide by zero");
        }
         break;
default:System.out.println("Invalid operator");
         
}
  }
}