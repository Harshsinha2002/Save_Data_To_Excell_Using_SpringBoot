package com.spring.excel.Service;

import org.apache.poi.xssf.usermodel.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.excel.Entity.Student;
import com.spring.excel.Repository.StudentRepository;

import jakarta.annotation.PostConstruct;

import java.io.*;
import java.util.List;

@Service
public class StudentService {
	
	@Autowired
	private StudentRepository studentRepository;
	
	@PostConstruct
	public void saveStudent()
	{
		List<Student> list = List.of(
				new Student("Harsh", "IT", "ADGIPS", 2424D),
				new Student("Bhawna", "CSE", "ADGIPS", 0808D),
				new Student("Shweta", "CSE", "ADGIPS", 1212D));
		
		studentRepository.saveAll(list);
	}
	
	public ByteArrayInputStream exportStudentData() throws IOException
	{
		List<Student> allStudents = studentRepository.findAll();
		
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Student");
		
		XSSFRow headRow = sheet.createRow(0);
		XSSFCell cell = headRow.createCell(0);
		cell.setCellValue("ID");
		
		headRow.createCell(1).setCellValue("NAME");
		headRow.createCell(2).setCellValue("BRANCH");
		headRow.createCell(3).setCellValue("COLLEGE");
		headRow.createCell(4).setCellValue("FEES");
		
		int rowIndex = 1;
		
		for(Student s : allStudents)
		{
			XSSFRow row = sheet.createRow(rowIndex);
			
			row.createCell(0).setCellValue(s.getId());
			row.createCell(1).setCellValue(s.getName());
			row.createCell(2).setCellValue(s.getBranch());
			row.createCell(3).setCellValue(s.getCollege());
			row.createCell(4).setCellValue(s.getFees());
			
			rowIndex++; 
		}
		
		workbook.write(out);
		return new ByteArrayInputStream(out.toByteArray());
		
	}
}
