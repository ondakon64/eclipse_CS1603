import java.time.LocalDate;

public class Lab1_Directory {
    
    public static void main(String[] args) { 
        
        String directory = System.getProperty("user.dir"); 
        String student = "2613879";
        LocalDate dateObj = LocalDate.now(); 
        Integer convertToNum = Integer.parseInt("34");
       
        System.out.println("Student: " + student); 
        System.out.println("Directory: " + directory);
        System.out.println("Date: " + dateObj);
        System.out.println(convertToNum);



        
    } 
}