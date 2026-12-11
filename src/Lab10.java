
public class Lab10 {
	public static void main(String[] args) {
		
		//Character.isAlphabetic -> only applies to singular character types
		char letter = 'e';
		System.out.println(Character.isAlphabetic(letter));
		
		//-------
		
		String[] grades = {"78", "65", "53", "68"};
		
		System.out.println(grades[0] + grades[1]);
		
		try {
			
			int grade_student1 = Integer.parseInt(grades[0]);
			int grade_student2 = Integer.parseInt(grades[1]);
			int grade_student3 = Integer.parseInt(grades[2]);
			int grade_student4 = Integer.parseInt(grades[3]);
			
		} catch (Exception e) {
			System.out.println("error message custom; not a number");
			System.out.println(e);
		}
		

	}
	
}
