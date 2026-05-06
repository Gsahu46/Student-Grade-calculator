package project.student.grade.calculator;

import java.util.ArrayList;

public class Student {
	
	String name;
	int rollNumber;
	
	ArrayList<Subject> subjects = new ArrayList<>();
	
	public Student(String _name, int _rollNumber) {
		
		this.name = _name;
		this.rollNumber = _rollNumber;
	}
	
	public void addSubject(Subject s) {
		subjects.add(s);
	}
	
	
	public double calculateAverage() {
		
		int total = 0;
		
		for(Subject s : subjects)
		{
			total = total + s.marks;
		}
		
		return total / subjects.size();
	}
}
