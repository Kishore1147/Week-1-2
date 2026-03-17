package Level1;

import java.util.Scanner;
public class q7 {
    public static void main(String[] args) {
        double area ;
        double radius_km , radius_miles ;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the radius in km : ");
        radius_km = input.nextDouble();
        area = (4/3)*3.14*radius_km*3*radius_km*3;
        radius_miles = radius_km*1.6;
        area = (4/3)*3.14*radius_miles*3*radius_miles*3;
        System.out.println("The volume of earth in cubic kilometers is " + radius_km + " and cubic miles is " + radius_miles );
    }
}
