package fIle;

import java.io.File;

public class FileClassDemo {

	public static void main(String[] args) {
		File f1=new File("resume.txt");
		System.out.println(f1.length());
		System.out.println(f1.getAbsolutePath());
		System.out.println(f1.lastModified());
		System.out.println(f1.canRead());
		System.out.println(f1.canWrite());
		System.out.println(f1.isFile());
		File f2=new File("sample");
		System.out.println(f2.isDirectory());
		System.out.println(f2.isFile());
		
	}

}
