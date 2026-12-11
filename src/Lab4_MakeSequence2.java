
public class Lab4_MakeSequence2 {


	public static void main(String[] args) {
		MakeSequence(5);
	}
	
	static void MakeSequence(int N){
	
		String res = "";
		
		if (N < 1) {
			res = "";
		}else {
	
			for (int num = 1; num <= N; num++) {
				
				for (int count = N ; count >= num; count--) {
					
					 
					 
					
					res = res + (Integer.toString(num));
					 
				
					
				}
					
			 
			    }
		}
		System.out.println(res);
	}
	


}



/*
 * public static String MakeSequence(int N) {

    String res = "";

    if (N < 1) {
			res = "";
		}else {
	
			for (int num = 1; num <= N; num++) {
				
				for (int count = N ; count >= num; count--) {
					
					 
					 
					
					res = res + (Integer.toString(num));
					 
				
					
				}
					
			 
			    }
		}

    return res;
}*/
