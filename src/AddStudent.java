import java.util.Scanner;

public class AddStudent extends Menu implements StudentOperation{
    DataStructures dataStructures=new DataStructures();
    Menu menu=new Menu();
    @Override
    public void methodOfOperation() {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Name:");
        String studentName=sc.nextLine();
        System.out.println("Enter Email:");
        String studentEmail=sc.nextLine();
        System.out.println("Enter Grade:");
        int studentGrade=sc.nextInt();

        if (dataStructures.studentEmail.contains(studentEmail)){
            System.out.println("This email already exists!");

        }

        dataStructures.studentName.add(studentName);
        dataStructures.studentEmail.add(studentEmail);
        dataStructures.studentNameAndGrade.put(studentName,studentGrade);

        System.out.println("Student Was Created!");

      menu.Menu();

    }




}
