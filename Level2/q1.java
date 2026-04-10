import java.util.Scanner;
public class q1 {
    public static void main(String[] args) {
        double number1,number2;
        double add,sub,mult,div;
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number1 : ");
        number1 = input.nextDouble();
        System.out.print("Enter number2 : ");
        number2 = input.nextDouble();
        add = number1+number2;
        if (number1>number2) {
            sub = number1-number2;
        }
        else if (number2>number1) {
            sub = number2-number1;
        } else {
            sub = 0;
        }
        mult = number1*number2;
        div = number1/number2;
        System.out.println("The addition, subtraction, multiplication, and division value of 2 numbers " + number1 + "and " + number2 + "is " + add + "," + sub + "," + mult + "and " + div);
    }
}
