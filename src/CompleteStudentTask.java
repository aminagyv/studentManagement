import java.util.LinkedList;
import java.util.Scanner;

public class CompleteStudentTask implements StudentOperation{
    DataStructures dataStructures=new DataStructures();
    Menu menu=new Menu();
    @Override
    public void methodOfOperation() {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Student Name:");
        String studentName=sc.nextLine();
        if (!dataStructures.studentName.contains(studentName)){
            System.out.println("There is no such student.");
        }

        LinkedList<String>task=dataStructures.studentTask.get(studentName);

        if (task.isEmpty()){
            System.out.println("No tasks assigned.");
        }else {
            String completeStudentTask=task.removeFirst();
            System.out.println("Complete Task: "+completeStudentTask);
        }
     menu.Menu();

    }


}
