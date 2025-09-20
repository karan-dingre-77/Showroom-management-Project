import java.util.Scanner;

public class Car implements dataAccess {

    String carname;
    String color;
    String fueltype;
    int price;
    String transmission;
    int carC = 0;

    @Override
    public void setData() {
        Scanner sc = new Scanner(System.in);
        System.out.print("      Enter car name  -> ");
        carname = sc.nextLine();
        System.out.print("      Enter car color -> ");
        color = sc.nextLine();
        System.out.print("      Enter fueltype  -> ");
        fueltype = sc.nextLine();
        System.out.print("    Enter price     -> ");
        price = sc.nextInt();
        sc.nextLine();
        System.out.print("    Transmission    -> ");
        transmission = sc.nextLine();
        carC ++;
    }

    @Override
    public void getData() {
        System.out.println();
        System.out.println("    Car name          : "+carname);
        System.out.println("    Car color         : "+color);
        System.out.println("    Car fuel Type     : "+fueltype);
        System.out.println("    Car price         : "+price);
        System.out.println("    Transmission Type : "+transmission);
    }
}
