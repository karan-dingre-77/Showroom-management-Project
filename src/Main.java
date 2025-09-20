import java.util.Scanner;

interface dataAccess {
    void setData();
    void getData();
}

public class Main {

    static void menu(){
        System.out.println("=================== Welcome to My Showroom ==========================");
        System.out.println(" 1] ADD SHOWROOM        2] ADD EMPLOYEE         3] ADD CAR");
        System.out.println(" 4] GET SHOWROOM        5] GET EMPLOYEE         6] GET CAR");

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Showroom[] showroom = new Showroom[10];
        Employee[] employee = new Employee[10];
        Car[] car = new Car[10];
        int showroom_counter = 0;
        int emp_counter = 0;
        int car_counter = 0;
        int choice = 100;

        while(choice!=0){
            menu();
            choice = sc.nextInt();

            while(choice!=0 && choice!=9){
                switch(choice){
                    case 1 :
                        showroom[showroom_counter] = new Showroom();
                        showroom[showroom_counter].setData();
                        showroom_counter ++;

                        System.out.println();
                        System.out.println(" -->1] ADD ONE MORE SHOWROOM       -->9] GO TO MENU       -->0] EXIT ");
                        choice = sc.nextInt();
                        break;

                    case 2 :
                        employee[emp_counter] = new Employee();
                        employee[emp_counter].setData();
                        emp_counter ++;

                        System.out.println();
                        System.out.println(" -->2] ADD ONE MORE EMPLOYEE       -->9] GO TO MENU       -->0] EXIT ");
                        choice = sc.nextInt();
                        break;

                    case 3 :
                        car[car_counter] = new Car();
                        car[car_counter].setData();
                        car_counter++;

                        System.out.println();
                        System.out.println(" -->3] ADD ONE MORE CAR       -->9] GO TO MENU       -->0] EXIT ");
                        choice = sc.nextInt();
                        break;

                    case 4 :
                        for(int i=0; i<showroom_counter; i++){
                            showroom[i].getData();
                        }
                        System.out.println();
                        System.out.println("You have added " + showroom_counter + " Showroom");
                        System.out.println();
                        System.out.println(" -->9] GO TO MENU       -->0] EXIT ");
                        choice = sc.nextInt();
                        break;

                    case 5 :
                        for(int i=0; i<emp_counter; i++){
                            employee[i].getData();
                        }
                        System.out.println();
                        System.out.println("You have added "+emp_counter + " employee");
                        System.out.println();
                        System.out.println(" -->9] GO TO MENU       -->0] EXIT ");
                        choice = sc.nextInt();
                        break;
                    case 6 :
                        for(int i=0; i<car_counter; i++){
                            car[i].getData();
                        }
                        System.out.println();
                        System.out.println("You have added " +car_counter+ " Cars" );
                        System.out.println();
                        System.out.println(" -->9] GO TO MENU       -->0] EXIT ");
                        choice = sc.nextInt();
                        break;
                    default:
                        System.out.print("please press Valid Number : ");
                        choice = sc.nextInt();
                }
            }

        }
        System.out.println();
        System.out.println(" THANK YOU FOR VISITING MY WEBSITE ");
    }
}