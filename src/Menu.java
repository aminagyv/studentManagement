import java.util.Scanner;

public  class Menu  {


public void Menu(){
    AddStudent addStudent=new AddStudent();
    AssingStudent assingStudent=new AssingStudent();
    CompleteStudentTask completeStudentTask=new CompleteStudentTask();
    ShowAllStudent showAllStudent= new ShowAllStudent() {

    };
    System.out.println("===== Student Management System =====\n"+
            "1. Add a new student\n"+
            "2. Assign a task to a student\n"+
            "3. Complete a student’s first task\n"+
            "4. Show all students with grade + email\n"+
            "5. Show the student with the highest grade\n"+
            "6. Exit");
    Scanner sc=new Scanner(System.in);
    int option=sc.nextInt();

    switch (option){
        case 1:addStudent.methodOfOperation();
            break;
        case 2:assingStudent.methodOfOperation();
            break;
        case 3:completeStudentTask.methodOfOperation();
            break;
        case 4:showAllStudent.methodOfOperation();
            break;
        case 5:
            break;
        case 6:
            System.out.println("EXIT");
    }
}





}

