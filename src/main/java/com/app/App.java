package com.app;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.configuration.Config;
import com.dao.StudentDao;
import com.dao.StudentDaoImpl;
import com.entities.Student;

public class App 
{
    public static void main( String[] args )
    {
        
    	System.out.println( "App start.");
    	
    		ApplicationContext applicationContext = new AnnotationConfigApplicationContext(Config.class);
    		
    		StudentDao studentDao = applicationContext.getBean("studentDaoImpl", StudentDaoImpl.class);
    		
    		Student student = applicationContext.getBean("student", Student.class);
    			student.setId(110);
    			student.setName("Yasir");
    			student.setCity("Nashik");
    		
    		// Create/Insert
//    		System.out.println(studentDao.insertStudent(student) + " student inserted.");
    		
    			
    		// Read/Fetch
    			// Single Object
//    				System.out.println(studentDao.getStudentById(101));
    			// All Objecct
//    				List<Student> list = studentDao.getAllStudents();
//    				for(Student s : list) {
//    					System.out.println(s);
//    				}
    			
    		// Update
//    			System.out.println(studentDao.updateStudent(student));
    			
    		// Delete/Remove
//    			System.out.println(studentDao.deleteStudent(110));
        
        System.out.println("App close.");
        
    }
}
