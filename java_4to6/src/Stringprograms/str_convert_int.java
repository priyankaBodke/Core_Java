package Stringprograms;

import java.util.Arrays;

public class str_convert_int {
	public void convert_int()
	{
		int k=300;
		String m=String.valueOf(k);
		System.out.println("integer :"+m);
	}
	public void convert_char()
	{
		char k='s';
		String m=String.valueOf(k);
		System.out.println("char :"+m);
	}
	public static void convert_char_array()
	{
		int k[]= {11,22,33,44};
		String m=String.valueOf(k);
		System.out.println("array :"+m);
	}
	public static void convert_char_double()
	{
		double k=123.33;
		String m=String.valueOf(k);
		System.out.println("double :"+m);
	}
	public static void convert_char_floate()
	{
		float k=12.33f;
		String m=String.valueOf(k);
		System.out.println("floate :"+m);
	}
	public static void convert_char_long()
	{
		long k=1233333;
		String m=String.valueOf(k);
		System.out.println("long :"+m);
	}
	public static void convert_char_array2()
	{
		char k[]= {'a','b',' ','c'};
		String m=String.valueOf(k);
		System.out.println("charector array :"+m);
	}
	public static void convert_char_subarray()
	{
		char k[]= {'a','b','r','c','e','r'};
		String m=String.valueOf(k,0,4);
		System.out.println("charector array whom to where :"+m);
	}
	public static void convert_char_object()
	{
		String s1="priya";
		
		String m=String.valueOf(s1);
		System.out.println("print string object :"+m);
	}
	public void str_split()
	{
		
		String s="my name is priyanka";
		String[] str1=s.split(" ");
		System.out.print(Arrays.toString(str1));
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		str_convert_int ob=new str_convert_int ();
		ob.convert_int();
		ob.convert_char();
		convert_char_array();
		convert_char_double();
		convert_char_floate();
		convert_char_long();
		convert_char_array2();
		convert_char_subarray();
		convert_char_object();
		ob.str_split();
	}

}
