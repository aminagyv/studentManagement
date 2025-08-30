public  class ShowAllStudent implements StudentOperation {
    DataStructures dataStructures = new DataStructures();
    Menu menu=new Menu();

    @Override
    public void methodOfOperation() {

        for (String name : dataStructures.studentName) {
            if (dataStructures.studentName.isEmpty()) {
                System.out.println("Student not listed");
            } else {
                System.out.println("Name: " + name);
            }
            for (String email : dataStructures.studentEmail) {
                if (dataStructures.studentEmail.isEmpty()) {
                    System.out.println("Email not found");
                } else {
                    System.out.println("Email: " + email);
                }
                for (Integer grade:dataStructures.studentGrade){
                    if (dataStructures.studentGrade.isEmpty()){
                        System.out.println("Grade not found");
                    }else {
                        System.out.println("Grade: "+grade);
                    }

                }


            }
        }

        menu.Menu();
    }


}