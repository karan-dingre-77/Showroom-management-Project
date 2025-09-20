import java.util.Scanner;

class Employee implements dataAccess{
    int emp_Id;
    String name;
    int age;
    String department;
    int employeeC = 0;

   public void setData(){
       Scanner sc = new Scanner(System.in);
       System.out.print("    Enter ID         -> ");
       emp_Id = sc.nextInt();
       System.out.print("    Enter age        -> ");
       age = sc.nextInt();
       sc.nextLine();
       System.out.print("    Enter name       -> ");
       name = sc.nextLine();
       System.out.print("    Enter department -> ");
       department = sc.nextLine();
       employeeC++;

    }
    public void getData() {
        System.out.println();
        System.out.println("    Employee ID   : " + emp_Id);
        System.out.println("    Employee Name : "+name);
        System.out.println("    Employee Age  : "+age);
        System.out.println("    Emp Department: "+department);


    }
}
