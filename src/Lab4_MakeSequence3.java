
public class Lab4_MakeSequence3 {
	public class Main {
		public static void main(String[] args) {
		MakeSequence(5);
		System.out.println("hello");
		}
		
	
	}
	public static String MakeSequence(int N) {

	    String res = "";

	    for(N = 0;N<=5;N++) {
	    		for(int x = 0; x <= N; x++) {
	    			System.out.println(x);
	    		}
	    }
	    
	    return res;
	}
	}

	


