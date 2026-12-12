
/*public class Lab_Assessment {
	public static void main(String[] args) {
		System.out.println(Hello("Faridah","Kelani", 19));
	}
	
	public static String Hello(String forename, String surname, int age) {
		return "Hello " + forename + " " + surname + " are you "+age+" years old?";
	}

}


import java.lang.Math;

public class Lab_Assessment {
	public static void main(String[] args) {
		
		System.out.println(B(0,2));
	}
	
	
	public static double B(double w, double h) {
		
		double result = 0;
		double two = 2;
		int negative_one = -1;
		
		if (w <= 0 || h <= 0) {
			return negative_one;
		}else {
			result = w/(Math.pow(h, two));
			
			return result;
		}
		
		
	}
}

*/

import java.lang.Math;

public class Lab_Assessment {
	public static void main(String[] args) {
		System.out.println(KineticEnergy(-9,5.4));
	}
	
	public static double KineticEnergy(double m, double v) {
		double energy = 0;
		int negative_one = -1;
		double two = 2;
		
		
		if (m< 0 || v < 0) {
			return negative_one;
		}else {
			energy = 0.5*m*(Math.pow(v, two));
			return energy;
		}
		
	}
	
	
}