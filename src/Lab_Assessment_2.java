//import java.lang.Math;


public class Lab_Assessment_2 {
	public static void main(String[] args) {
		
		char [] arr2 = {'a','b','c'};
		char an = 'b';
		//System.out.println(JoulesToWattHours(20000000));
		System.out.println(CharacterCounterC(arr2,an));
		//System.out.println(CharacterCounterA(arr2,'a'));
	}
	//{'q','w','e','r','t','t'}
	
	public static double JoulesToWattHours(double j) {
		
		
		if (j<=0) {
			return -1;
		}else if (j > 1000000){
			return -2;
		}else {
			return j/3600;
		}
		
		
	}
	
	
	public static int CharacterCounterC(char s[], char c) {
		int count = 0;
		if (s != null) {
			return -3;
		}else if (s.length == 0) {
			return -3;
		}else {
		for (int x = 0; x <= s.length;x++) {
			if (c == x) {
				count = count + 1;
				}
        			
        }
		return count;
		}
	}
		
	
	public static int Quadrant(String x, String y) {
		
		int result = 0;
		
		
		
		try {
			int x_int = Integer.parseInt(x);
		
			int y_int = Integer.parseInt(y);
			
			if (x_int>0 && y_int>0) {
				result = 1;
			}else if(x_int<0 && y_int>0) {
				result = 2;
				
			}else if(x_int<0 && y_int<0) {
				result = 3;
			}else if (x_int>0 && y_int<0) {
				result = 4;
			}
			return result;
		}catch(NullPointerException e){
			return -1;
		}catch(NumberFormatException e) {
			return -2;
		}
		
		
		
		

	}
	//}

//public static int CharacterCounterA(char s[], char c) {
	//int count = 1;
	//char x = s[0];
	//return x;
	//for (int x = 0; x <= s.length;) {
		//return x;
	//}
	
	
}
//}
