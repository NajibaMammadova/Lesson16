package Lesson12;
import java.util.ArrayList;
import java.util.List;
public class Main {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Manager(5000));
        employees.add(new Engineer(25000));
        employees.add(new Intern(1500));

        double total=0;
        for(Employee e:employees){
            total+=e.getSalary();
            System.out.println(e.getClass().getSimpleName()+"salary:"+e.getSalary());

            }
        System.out.println("Total salary:"+total);

    }
}
