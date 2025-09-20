
import java.util.Scanner;

 class Showroom implements dataAccess{
     String showRoom_name;
     String showRoom_address;
     String total_employee;
     int total_cars = 0;
     String manager_name;

    public void setData(){
        Scanner sc = new Scanner(System.in);
        System.out.print(" Enter showroom name   -> ");
        showRoom_name = sc.nextLine();
        System.out.print(" Enter Address         -> ");
        showRoom_address = sc.nextLine();
        System.out.print(" Enter total Employees -> ");
        total_employee = sc.nextLine();
        System.out.print(" Enter manager name    -> ");
        manager_name = sc.nextLine();
        total_cars ++ ;
    }
    public void getData(){
        System.out.println();
        System.out.println("Showroom name   : " + showRoom_name);
        System.out.println("Address         : " + showRoom_address);
        System.out.println("Total Employees : " + total_employee);
        System.out.println("Manager name    : " + manager_name);

    }
}
