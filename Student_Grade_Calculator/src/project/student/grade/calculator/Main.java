package project.student.grade.calculator;

public class Main {

	public static void main(String[] args) {
		
		Student s1 = new Student("Gaurav Sahu", 16);
		
		s1.addSubject(new Subject("Maths", 95));
		s1.addSubject(new Subject("Science", 82));
		s1.addSubject(new Subject("Social Science", 86));
		s1.addSubject(new Subject("English", 88));
		s1.addSubject(new Subject("Hindi", 93));
		
		ReportCard.printReport(s1);
		

	}

}
