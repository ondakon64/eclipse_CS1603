import java.lang.Math;

public class Lab_CheatSheet {
	public static void main(String[] args) {
		int thing1 = 10;
		int thing2 = 5;
		int thing3 = 10;
		int thing4 = 5;

		//conversions//
		Integer.parseInt("1"); // convert string to integer
		Integer.toString(4); // converts integer to string
		Character.isAlphabetic('A');
		String.valueOf(" ").isBlank();//checks if the space is blank
		
		Character.toString(' '); //converts a character to a string
		String s = "ABC"; // establishes a new variable
		System.out.println(s.charAt(0)); //picks out a letter out of a word
		
		///for formulas//
        System.out.println(" ");
		System.out.println(PhysicsSpeedFormula(thing1,thing2));
		System.out.println(PhysicsAccelerationFormula(thing1, thing3, thing4));
		System.out.println(PhysicsVolumeFormula(thing1,thing2));
		System.out.println(PhysicsPerimeterFormula(thing1, thing2));
		// value
		int line = 3;
		
		String e = String.valueOf(line);
		String.valueOf(" ").isBlank(); //converts space into true string value and checks whether it is blank or not
				
		System.out.println(e + "string");
		///////
		/// "" = string. '' = char
		
	//////the compare statements///////
		//if statement long------------------
		int x = 33;
		
		if (x == 34) {
			System.out.println("x is equal to 34.");
		} else {
			System.out.println("x is not equal to 34");
		}
		
		
		//if statement short------------------
		String y;
		String z = "hello";
		y = (z == "hello")?"yep":"nop";
		System.out.println(y);
		
		
		
		
		//switch case, comparison for one variable only------------------
		
		switch (x)
		{
		case 34:
			System.out.println("switch case 34");
			break;
		case 35:
			System.out.println("switch case 35");
		default:
			System.out.println("switch case end");
		
			
		};
		
		//// try catch
	
		System.out.println("-----------");
		try {
			int [] number = {20, 10, 40};
			String [] letter = new String [5];
			number[5] = 30;
			letter[0] = "a";
		}catch (Exception a){
			System.out.println("error");
		{}}finally {
			System.out.println("debug complete");
		}
		System.out.println("-----------");
		
		///another example
		
		
		String [] grades = {"78", "65", "52rrr", "48z@"};
		
		

		
		try {
			int student1 = Integer.parseInt(grades[0]);
			int student2 = Integer.parseInt(grades[1]);
			int student3 = Integer.parseInt(grades[9]);
			int student4 = Integer.parseInt(grades[3]);
		}
		catch(ArrayIndexOutOfBoundsException b) 
		{
			System.out.println("Invalid test score format");
			System.out.println(b);
		}catch(ArithmeticException b) {
			System.out.println("Unable to divide by 0.");
			System.out.println(b);
		}finally {
			System.out.println("debugging complete");
		}
		
		///////the loops///////
		//for loop---------
		int b = 0;
		System.out.println("for loop");
		for (int a = 1;a<7;a++) {
			System.out.println(b);
			b+= 1;
		}
		
				////hard example: nested loop://///
		
		
				/*for (int number = 1; num <= N; num++) {
					
					for (int count = 1; count <= num; count++) {
						
						res = res + (Integer.toString(num));
						
					}
				 
				    } 
		
		    		return res;*/
				
		
		//do loop----------
		int c = 0;
		do {
			System.out.println("do loop");
		
		}while(c == 1);
		
		//while loop--------
		int d = 0;
		while(d==1) {
			System.out.println("while loop");
		}
		
		
		
		
		
	}
	
	
	
	
///////formulas///////
/// distance/speed/time
	public static double PhysicsSpeedFormula(double distance, double time) {
		double speed = 0;
		
		if (distance <= 0 || time <= 0) {
			System.out.println("invalid input");
		}else {
			speed = distance/time;
		}
		return speed;
	}
	
	public static double PhysicsAccelerationFormula(double initial_velocity, double acceleration, double time) {
		double distance = 0;
		if(initial_velocity <=0 || acceleration <=0 || time <=0) {
			System.out.println("invalid input");
		}else {
			distance = (initial_velocity*time)+((0.5*acceleration*(Math.pow(time,2))));
		}
		
		return distance;
	}
	
	public static double PhysicsVolumeFormula(double radius, double height) {
		double volume = 0;
		if(radius <=0 || height <=0 ) {
			System.out.println("invalid input");
		}else {
			volume = (Math.PI)*(radius)*(height);
		}
		return volume;
	}
	
	public static double PhysicsPerimeterFormula(double length, double width) {
		double perimeter = 0;
		if(length <=0 || width <=0) {
			System.out.println("invalid input");
		}else {
			perimeter = 2*(length)*(width);
		}
		return perimeter;
	}
	
	
	
	
}

