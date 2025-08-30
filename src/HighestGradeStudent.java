import java.security.KeyStore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class HighestGradeStudent implements StudentOperation{
    DataStructures dataStructures=new DataStructures();
    Menu menu=new Menu();
    @Override
    public void methodOfOperation() {
        if (dataStructures.studentNameAndGrade.isEmpty()){
            System.out.println("Student not listed");
        }

        ArrayList<String>highestGrade=new ArrayList<>();
        int maxGrade=Integer.MIN_VALUE;
        for (Map.Entry <String,Integer>studentGrade:dataStructures.studentNameAndGrade.entrySet()){

        }
       menu.Menu();

    }
}
