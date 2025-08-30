public class Main {
    public static void main(String[] args) {
        Menu menu=new Menu();
        menu.Menu();
        AddStudent addStudent=new AddStudent();
        addStudent.methodOfOperation();
        AssingStudent assingStudent=new AssingStudent();
        assingStudent.methodOfOperation();
        CompleteStudentTask completeStudentTask=new CompleteStudentTask();
        completeStudentTask.methodOfOperation();
        DataStructures dataStructures=new DataStructures();
        HighestGradeStudent highestGradeStudent=new HighestGradeStudent();
        highestGradeStudent.methodOfOperation();
        ShowAllStudent showAllStudent=new ShowAllStudent();
        showAllStudent.methodOfOperation();
    }
}
