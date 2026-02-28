
import java.util.*;

public class GradeCalculator {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalmarks=0;
        System.out.println("*****-Student Grade Calculator-*****");
        System.out.println("\nEnter Total No.Of Subjects");
        int sub= sc.nextInt();
        System.out.println("Enter Marks out off 100\n--------");
        for(int i=1;i<=sub;i++){
            System.out.println("Enter Marks for Subject- "+i);
            int marks= sc.nextInt();
            totalmarks+=marks;
        }
        float avg = (float)totalmarks/sub;
        String Grade= grade(avg);
        System.out.println("--------\nResult-\nTotal Marks= "+totalmarks+"/"+(sub*100));
        System.out.println("Average Percentage= "+avg+"%");
        System.out.println("Grade= "+Grade);
    }   
    public static String grade(float avg){
        if(avg>=90.0){
            return "A+";
        }
        else if(avg>=80){
            return "A";
        }
            else if(avg>=70){
            return "B+";
        }
                else if(avg>=60){
            return "B";
        }
        else if(avg>=40){
            return "C";
        }
        else return "Fail";
        
    }
        
    
}