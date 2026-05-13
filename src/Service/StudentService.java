package Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

import entity.Gender;
import entity.Student;
import helper.FileHelper;
import helper.StudentHelper;

public class StudentService {
   
	Scanner scanner = new Scanner(System.in);
	public void saveStuent() {
		int n = StudentHelper.getInteger("Enter number to input : ");
		for(int i=0;i<n;i++) {
			System.out.println("Student["+(i+1)+"]:");
			Student student = StudentHelper.createStudent();
			FileHelper.saveDataToFile(student.toFile());
		}	
	}
	
	private Student toStudent(String text) {
		String[] data = text.split(",");
		int id = Integer.parseInt(data[0]);
		String name = data[1];
		Gender gender = Gender.valueOf(data[2]);
		LocalDate DOB = LocalDate.parse(data[3]);
		LocalDateTime createTime = LocalDateTime.parse(data[4]);
		
		Student student = new Student(id, name, gender, DOB, createTime);
		
		return student;	
	}	
	
	public List<Student> getStudent (){
		List<String> data = FileHelper.readData();
		List<Student> students = new ArrayList<>();
		for(String text : data) {
			Student student = toStudent(text);
			students.add(student);
		}
		return students;
	}
	
	public int menuOption() {
		int option;
		System.out.println("""
				=================> STUDENT MANAGEMENT<==================
					[1]. Create Student 
					[2]. Show All Student
					[3]. Sort Student By Id
					[3]. Search Student
					[5]. Update Student
					[6].Delete Student
					[7].Exit
				========================================================
				""");
		System.out.print("Select An Option : ");
		
		return option = scanner.nextInt();	
	}
	
	public void ShowAllStudent(List<Student> students) {
		for(Student st : students) {
			System.out.println(st.toString());
		}
	}
	
	public int Menu(String work) {// sort search update delete
		int option ;
		System.out.println("-------------------------------------");
		System.out.println("[1]."+ work + " student by id");
		System.out.println("[2]."+ work + " student by name");
		System.out.println("[0].back to home page");			
		System.out.println("-------------------------------------");
					
		return option = StudentHelper.getInteger("choose option to " + work + ": ");
	}

	public void sortStudent(List<Student> students) {
		int choice;
		while(true) {
			choice = Menu("sort");
			if(choice ==1) {
				students.sort((s1,s2)->s2.getId()-s1.getId());ShowAllStudent(students);
			}else if(choice == 2) {
				students.sort(Comparator.comparing(Student::getName).reversed());ShowAllStudent(students);
			}else if(choice == 0) {
				break;
			}else {
				System.out.println("Your choice is there aren't int menu!! , try again!!");
			}
		}
	}
	
	public void searchStudent(List<Student> students) {
		int option;
		while(true) {
			option = Menu("Search ");
			if(option == 1) {
				int key = StudentHelper.getInteger("Enter ID to find Student : ");
				Student student = findStudentById(students, key);
				if(student == null) {
					System.out.println("Not found Student id : "+key);
				}
				System.out.println("Found student id : " + key);
				System.out.println(student.toString());
			}
			
			else if(option==2) {
				
				String name = StudentHelper.gaeString("Enter name to find Student : ");
				Student student = findStudentByName(students, name);
				if(student == null){
					System.out.println("Not found Student name : " + name + "\ntry again !!");
				}
				System.out.println("Found student name : " + name);
				System.out.println(student.toString());
			}else if(option == 0) {
				break;
			}else {
				System.out.println("Not option for you !!; place check!!");
			}
		}
	}
	
	public void udateStudent(List<Student> students) {
		while(true) {
			int option = Menu("Update ");
			if(option == 1) {
				int key = StudentHelper.getInteger("Enter ID Finde to student : ");
				Student student = findStudentById(students, key);
				
				if(student == null) {
					System.out.println("Not found Student id : "+key);
					continue;
				}
				newData(student);
				FileHelper.writeFileUpdate(students);	
			}else if(option == 2) {
				String name = StudentHelper.gaeString("Enter name to find student : ");
				Student student = findStudentByName(students, name);
				if(student == null) {
					System.out.println("Not student name : "+name);
					continue;
				}
				newData(student);
				FileHelper.writeFileUpdate(students);
			}else if(option == 0) {
				break;
			}else {
				System.out.println("Invalid option!!!");
			}
			
		}
		
		
	}
	
	public void removeStudent(List<Student> students) {
		while(true) {
			int option = Menu("go to update ");
			if(option ==1) {
				int key = StudentHelper.getInteger("\tEnter id to student : ");
				Student student = findStudentById(students, key);
				if(student == null) {
					System.out.println("not fund student's id : " + key );
					continue;
				}
				students.remove(student);
				FileHelper.writeFileUpdate(students);
				System.out.println("student : "+key+ " has been delete !!!");
			}else if(option == 2) {
				String name = StudentHelper.gaeString("\tEnter name to fine student : ");
				Student student = findStudentByName(students, name);
				if(student == null) {
					System.out.println("not fund student's name : " + name );
					continue;
				}
				students.remove(student);
				FileHelper.writeFileUpdate(students);
				System.out.println("student : "+name+ " has been delete !!!");
			}else if(option == 0) {
				break;
			}else {
				System.out.println("Invalid option!!!");
			}
			
		}
	}
	public void newData(Student student) {
		String name;
		while(true) {
			name = StudentHelper.gaeString("\tEnter new name : ");
			if(!name.isEmpty() || name.matches("[a-zA-Z ]+")) {
				break;
			}
			System.out.println("Name must be chatator !!! and mustn't be null!!");
		}
		Gender gender;
		while(true) {
			String sex = StudentHelper.gaeString("\tEnter new gender(MAME/FEMALE) : ").toUpperCase();
			if(sex.equals("MALE")||sex.equals("FEMALE")) {
				gender = Gender.valueOf(sex);
				break;
			}
			System.out.println("\tgender must be (male/femal) : ");
		}
		
		LocalDate birthday;
		while(true) {
			try {
				String DOB = StudentHelper.gaeString("\tEnter new date of birth(yyyy-mm-dd) : ");
				birthday = LocalDate.parse(DOB);
				break;
			}catch (Exception e) {
				System.out.println("invalid data ot birth !!! , try again");
			}
		}
		student.setName(name);
		student.setGender(gender);
		student.setDOB(birthday);
	}
	
	
	public Student findStudentById(List<Student> students,int key) {
		for(Student st : students) {
			if(key == st.getId()) {
				System.out.println("Found Student name : " + key);

				return st;
			}
		}
		return null;
	}

	public Student findStudentByName(List<Student> students,String key) {
		for(Student st : students) {
			if(st.getName().toLowerCase().equals(key)) {
				System.out.println("Found Student name : " + key);
				return st;
			}
		}
		return null;
	}
}















