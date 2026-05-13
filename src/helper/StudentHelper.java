package helper;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

import entity.Gender;
import entity.Student;

public class StudentHelper {
	private static int cont = 0;
	static Scanner scanner = new Scanner(System.in);
	
	public static String gaeString(String label) {
		System.out.print(label);
		return scanner.nextLine();
	}
	
	public static int getInteger(String label) {
		return Integer.parseInt(gaeString(label));
	}
	
	public static int findMaxId() {
		List<String> data = FileHelper.readData();
		if(data==null || data.size()==0) {
			return 0;
		}
		String lastData = data.get(data.size()-1);
		if(lastData==null || lastData.isEmpty()) {
			return 0;
		}
		String[] lastStudent = lastData.split(",");
		return Integer.parseInt(lastStudent[0]);
	}
	
	public static Student createStudent() {
		StudentHelper.cont = findMaxId();
		String name;
		while(true) {
			name = StudentHelper.gaeString("\tEnter student's name : ");
			if(!name.isEmpty() && name.matches("[a-zA-Z ]+")) {
			break;	
			}
			System.out.println("\tName must not null or must be charater !");
		}
		
		String sex;
		while(true) {
			sex = StudentHelper.gaeString("\tEnter studen's gender : ").toUpperCase();
			if(!sex.isEmpty() && (sex.matches("MALE") || sex.matches("FEMALE")))break;
			System.out.println("\tGender must be (male/female) !!");
		}
		String dateOfBirth;
		LocalDate DOB ;
		while(true) {
			try {
				dateOfBirth = StudentHelper.gaeString("\tEnter birthdaty(yyyy-mm-dd) : ");
				DOB = LocalDate.parse(dateOfBirth);
				LocalDate today = LocalDate.now();
				int age = Period.between(DOB, today).getYears();
				if(age > 6) {
					break;
				}
				System.out.println("\tAge must by greater than 6 !!!");
			}catch (DateTimeParseException e) {
				System.out.println("\tcheck your birth day !!");
				
			}
		}
		Gender gender = Gender.valueOf(sex);
		LocalDateTime createTime = LocalDateTime.now();
		
		int id = ++StudentHelper.cont;
		
		Student student = new Student(id, name, gender, DOB, createTime);
			
		return student;
	}
		
}
	
	
	
	
	
	
	
	
	
	
	

