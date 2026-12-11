
public class Lab4_MakeSequence {
	
	public static void main(String[] args) {
		MakeSequence(5);
	}
	
	static void MakeSequence(int N){
	
		String res = "";
	
		for (int num = N; num >= 1; --num) {
			
			for (int count = num; count >= 1; --count) {
				
				 
				 
				
				res = res + (Integer.toString(num));
				 
			
				
			}
				
		 
		    }
		System.out.println(res);
	}
	


}
/*for range in one to n,
 * for range one to n, print the number that number of times, add one*/

/*s = (u*t) + (0.5*a*(t**2))*/
/*v = 3.142*(r**2)*(h)*/
/*p = 2*(l+r)*/





/*public static String MakeSequence(int N) {

    String res = "";

    for (int num = 1; num <= N; num++) {
			
			for (int count = 1; count <= num; count++) {
				
				res = res + (Integer.toString(num));
				
			}
		 
		    } 

    return res;
}*/