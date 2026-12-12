
public class bel {
	public static void main(String [] args) {
		//System.out.print(Numbers());
		System.out.println(ArrayTime());
		System.out.println(ArrayTime_2());
				
	}
	
	public static String Numbers() {
		String result = "";
		for(int x = 0; x<=10;x+=2)//
		{
			result = result+(Integer.toString(x));
		}
		return result;
	}
	
	public static String ArrayTime() {
		Integer [] x = {1,2,3}; 
		String array_result="";
		
		for (int i = x[0]; i<=x.length;i++) {
			array_result = array_result + (Integer.toString(i));
		}
		return array_result;
	}
	
	public static String ArrayTime_2() {
		String array_result_2 = "";
		Integer [] y = new Integer [5];
		
		y[0] = 1;
		for (int i =0; i<5;i++) {
			y[i] = 1;
			array_result_2 = array_result_2 + (Integer.toString(i));
		}
		return array_result_2;
	} 
}

	


