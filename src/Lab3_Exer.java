
public class Lab3_Exer {
	public static void main(String arg[]) {
		String month = "September";

		Integer daysinmonth = 0;

		switch(month)
		{
		    case "January", "March","May", "July", "August", "October","December":
		        daysinmonth = 31;
		        break;
		    case "February":
		        daysinmonth = 28;
		        break;
		    case "April", "", "September", "November":
		        daysinmonth = 30;
		        break;
		    
		    default:
		        daysinmonth = -1;
		        break;
		}

		System.out.println("Days in month " + month + " = " + daysinmonth);
	}

}

/*
 * public class Lab3_Excer2{
    public static void main(String[] args) {
        String month = "September";
        int daysinmonth = 0;
        
        switch (month)
        {
            case "January":
                daysinmonth = 31;
            break;
            
            case "February":
                daysinmonth = 28;
            break;
            
            case "September":
                daysinmonth = 30;
            break;
            
        default :
            System.out.println("Invalid month");
        }   
        System.out.println("Days in month " + month + " = " + daysinmonth);
    }
}*/
