import java.util.Scanner;
public class Gradebook {
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        System.out.println("Enter student name: ");
        String name = input.nextLine();
        System.out.println();
        System.out.println();

        System.out.println("Pulling up " + name +"'s grades:");
        System.out.println();
        System.out.println();


        System.out.println("==============");
        System.out.println("Here is " + name + "'s Gradebook");
        System.out.println("==============");
        System.out.println();
        System.out.println();
        System.out.println();


        String[] Header = {"Assignment", "Grade", "Weight"};
        String[] Essay = {"Essay", "90", "0.15"};
        String[] Quiz = {"Quiz", "80", "0.15", "75", "70"};
        String[] Homework = {"Homework", "100", "0.10"};
        String[] Test = {"Test", "0.75", "0.40"};
        String[] Project = {"Project", "0.70", "0.20"};

        String[][] gradebook = {Header, Essay, Quiz, Homework, Test, Project};

        for(String[] grades : gradebook){
            for(String student : grades){
                System.out.print(student + " ");
            }
            System.out.println();
        }


    }

}
