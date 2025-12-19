package model;

public class student extends user{
	
	private String course;

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}
	

	public void display() {
			System.out.println("Student Id : "+getId()+" Student Name : "+getName()
			+" Student's Course : "+getCourse());
		
	}




}
