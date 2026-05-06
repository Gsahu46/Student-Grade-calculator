package project.student.grade.calculator;

public class ReportCard {
	
	
	public static final String RESET = "\u001B[0m";
	public static final String BLACK_BG = "\u001B[40m";
	public static final String RED_TEXT = "\u001B[91m";
	public static final String GREEN_TEXT = "\u001B[92m";
	public static final String BOLD = "\u001B[1m";
	public static final String ITALIC = "\u001B[3m";
	
	public static void printReport(Student s) {
		
		System.out.println(GREEN_TEXT + BOLD + BLACK_BG + "     Report Card     " + RESET) ;
		
		System.out.println(RED_TEXT + BOLD +"Name: "+ RESET + s.name);
		System.out.println(RED_TEXT + BOLD +"Roll Number: " + RESET + s.rollNumber);
		
		System.out.println();
		
		for(Subject sub: s.subjects) {
			System.out.println(RED_TEXT + BOLD + sub.subjectName + ": "+ RESET + sub.marks);
		}
		
		double avg = s.calculateAverage();
		
		System.out.println();
		System.out.println(RED_TEXT + BOLD +"Average: " + RESET + avg);
		
		if(avg > 90) {
			System.out.println(RED_TEXT + BOLD +"Grade: " + RESET + "A");
		}
		else if(avg >= 75) {
			System.out.println(RED_TEXT + BOLD +"Grade: "+ RESET + "B");
		}
		else if(avg >= 60) {
			System.out.println(RED_TEXT + BOLD +"Grade: " + RESET + "C");
		}
		else if(avg >= 40) {
			System.out.println(RED_TEXT + BOLD +"Grade: " + RESET + "D" );
		}
		else {
			System.out.println(RED_TEXT + BOLD + BLACK_BG + "Fail" + RESET);
		}
		
		
		
	}

}




















