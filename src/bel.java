
public class bel {
	public static void main(String [] args) {
		
		System.out.println(MakeSequence(5));
		
		}
		
	
	
	/*public static String MakeSequence(int N) {

	    String res = "";

	    for(int n = 1;n<=N;n++) {
	    		for(int x = 1; x <= n; x++) {
	    			res = res+(Integer.toString(n));
	    			
	    		}
	    }
	    
	    return res;
	}*/
	
	public static String MakeSequence(int N) {

	    String res = "";

	    for(int n = N;n>=1;--n) {
	    		for(int x = n; x >= 1; --x) {
	    			res = res+(Integer.toString(n));
	    			
	    			
	    			
	    		}
	    }
	    
	    return res;
	}
	

	}
	

	


