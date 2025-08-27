import java.util.ArrayList;
import java.util.Scanner;
class Student{
    String name;
    double score;

    Student(String name,double score){
        this.name = name;
        this.score = score;
    }
}

class StudentGrade{
    public static void main(String args []){
        Scanner scan = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<Student>();
        System.out.print("Enter the number of students: ");
        int n = scan.nextInt();
        scan.nextLine();
        for(int i =0;i<n;i++){
            System.out.println("Enter name of students "+(i+1) + ":");
            String name =scan.nextLine();
            System.out.println("Enter score of " + name + ": ");
            double score = scan.nextDouble();
            scan.nextLine();
            students.add(new Student(name, score));
        }
        double total = 0 ,highest = Double.MIN_VALUE,lowest =Double.MAX_VALUE;
        String highestScorer ="", lowestScorer ="";
        for(Student s : students){
            total+= s.score;
            if(s.score > highest){
                highest =s.score;
                highestScorer = s.name;
            }
            if(s.score < lowest){
                lowest =s.score;
                lowestScorer = s.name;
            }
        }
        double average = total / students.size();

        
        System.out.println("\n--- Student Grades Summary Report ---");
        for (Student s : students) {
            System.out.println("Name: " + s.name + ", Score: " + s.score);
        }

        System.out.printf("\nAverage Score: %.2f\n", average);
        System.out.println("Highest Score: " + highest + " (by " + highestScorer + ")");
        System.out.println("Lowest Score: " + lowest + " (by " + lowestScorer + ")");
    }
}
    
