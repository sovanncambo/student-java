package Application;

import java.util.ArrayList;
import java.util.List;

import Service.StudentService;
import entity.Student;

public class StudentApp {

	public static void main(String[] args) {
		
		StudentService studentService = new StudentService();
		List<Student> students = studentService.getStudent();
		
		while(true) {
			int option = studentService.menuOption();
			switch(option) {
				case 1->{
					studentService.saveStuent();break;
				}
				case 2->{
					studentService.ShowAllStudent(students);break;
				}
				case 3->{
					studentService.sortStudent(students);
				}
				case 4->{
					studentService.searchStudent(students);break;
				}
				case 5->{
					studentService.udateStudent(students);
				}
				case 6->{
					studentService.removeStudent(students);
				}
				case 7->{
					return ;
				}
			}
		}
		
	}

}