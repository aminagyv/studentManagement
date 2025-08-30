import java.util.Scanner;

public class AssingStudent implements StudentOperation{
    DataStructures dataStructures=new DataStructures();
    Menu menu=new Menu();
    @Override
    public void methodOfOperation() {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter name:");
        String name=sc.nextLine();
        System.out.println("Task description::");
        String taskDescription=sc.nextLine();

        dataStructures.studentTask.get(name).add(taskDescription);

        System.out.println("Task description "+name+"was added!");

        menu.Menu();
    }



}
