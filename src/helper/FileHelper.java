package helper;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import entity.Student;

public class FileHelper {
	private static String fileName = "D:/DATA_text/Student/Student2.txt";
	
	public static void saveDataToFile(String data) {
	File file = new File(fileName);
		try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file,true))){
			bufferedWriter.write(data);
			bufferedWriter.newLine();
		} catch (IOException e) {
			e.printStackTrace();
		}
		System.out.println("Add to file succese!");
	}
	
	
	public static void writeFileUpdate(List<Student> studeents) {
		File file = new File(fileName);
		try {
			file.getParentFile().mkdirs();
			try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file))){
				for(Student st : studeents) {
					bufferedWriter.write(st.toFile());
					bufferedWriter.newLine();
				}
			}
			System.out.println("Student has been update !!!");
		}catch (IOException e) {
			e.getMessage();
		}
	}
	 public static List<String> readData(){
		 List<String> dataList = new ArrayList<>();
		 File file = new File(fileName);
		 file.getParentFile().mkdirs();
		 if(!file.exists()) {
			try {
					file.createNewFile();
			} catch (IOException e) {
				e.printStackTrace();
			}
		 }
		 try(BufferedReader bufferedReader = new BufferedReader(new FileReader(file))){
			 String line;
			 while((line=bufferedReader.readLine())!=null) {
				 if(!line.trim().isEmpty()) {
					 dataList.add(line);
				 }
			 }
		 }catch (IOException e) {
			System.out.println(e.getMessage());
		}
		 return dataList;
	 }
}
