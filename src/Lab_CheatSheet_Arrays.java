
//https://www.geeksforgeeks.org/java/multidimensional-arrays-in-java/

public class Lab_CheatSheet_Arrays {
	
	    public static void main(String[] args){
	    		//!!!!!!arrays in java have a fixed size - appending is not possible!!!!!!//////
	      	// initialising a 1d array
	        
	        int [] arr2 = {1,2,3};
	        
	        
	        // printing said array
	        
	        for (int x = arr2[0]; x <= arr2.length;x++) {
	        		System.out.println(x);
	        }
	        System.out.println();

	      	// initialising a 2d array
	        int[][] arr = { { 1, 2 }, { 3, 4 } };
	        
	        // printing said array
	        for (int i = 0; i < 2; i++){
	            for (int j = 0; j < 2; j++)
	                System.out.print(arr[i][j]+" ");
	          	System.out.println();
	        	}
	        
	        //////////////value management///////////////////
	        // initialising an empty 1D array
	       
			String [] letter = new String [5];
		
			// adding a value to one of its empty slots:
			
			letter[0] = "a";
			
			// populating the whole array and then printing it
			
			/*public static String ArrayTime_2() {
				String array_result_2 = "";
				Integer [] y = new Integer [5];
				
				y[0] = 1;
				for (int i =0; i<5;i++) {
					y[i] = 1;
					array_result_2 = array_result_2 + (Integer.toString(i));
				}
				return array_result_2;
			} */
			
			// initialising a full empty 1D array
			int [] number = {20, 10, 40};
			
			// replacing a value 
			number[5] = 30;
			
	        

	        
	    }
	}


/*
 * public static int [] OneDArray() {
	/////arrays//////
	/// size cannot be changed once declared
			 // array initialised with one space, contains 10 spaces
			int [] T = new int [10];
			
			// populate
			for(int i=0;i<10;i++) {
				T[i] = 1;
			}
		
			return T;
	}*/
