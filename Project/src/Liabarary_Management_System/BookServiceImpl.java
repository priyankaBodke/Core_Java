package Liabarary_Management_System;

import java.util.List;
import java.util.Scanner;

import javax.xml.validation.Validator;

public class BookServiceImpl implements BookServiceInterface{
	//public static final String 
Scanner sc=new Scanner(System.in);
Validator validator =new Validator();
List<Book> books=new ArrayList<>();
	@Override
	public void addBook() {
		String bookid=validator.validateId();
		
	}

	@Override
	public void showAllBooks() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void showAllAvalaibleBook() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void borrowBook() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void retuenBook() {
		// TODO Auto-generated method stub
		
	}

}
