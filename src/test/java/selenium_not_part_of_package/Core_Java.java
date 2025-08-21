package selenium_not_part_of_package;

import java.util.ArrayList;
import java.util.Scanner;

import org.testng.annotations.Test;

public class Core_Java 
{
   
	@Test
	public void reverse_string_using_library_function()
	{
		String str="madam";
		
		StringBuilder sbr = new StringBuilder(str);
		
		if(str.equalsIgnoreCase(sbr.reverse().toString()))
		{
			System.out.println(str + " is palindrom");
		}
		else
		{
			System.out.println(str + " is not palindrom");
		}
		
		System.out.println(sbr.reverse());

	}
	
	@Test
	public void string_reverse_without_library_function()
	{
		String str = "Satara";
		
	    char[] str_array =  str.toCharArray();
	    
	    char to_array[]= new char[str_array.length];
	    	    
	    int j=0;
	    
	    for(int i=str_array.length-1;i>=0;i--)
	    {
	    	to_array[j]=str_array[i];
	    	j++;
	    }
	    
	    
	    System.out.println("reveresed strig is " + new String(to_array));
	     
	}
	
	@Test
	public void reversing_number_without_using_library()
	{
		int num=1678945;
	    String str = new String(new Integer(num).toString());	
	    System.out.println(str);
	    StringBuilder revers_num = new StringBuilder();
	    for(int i=str.length()-1;i>=0;i--)
	    {
	    	revers_num.append(str.charAt(i));
	    }
	    System.out.println(Integer.parseInt(revers_num.toString()));
	}
	
	@Test
	public void add_numbers_in_array()
	{
		int arr[] = {10,20,30,40,50,60};
		
		int sum=0;
		for(int i=0; i<arr.length; i++)
		{
			sum=sum+arr[i];
		}
		System.out.println("Addition "+sum);
	}
	
	@Test
	public void min_max_from_array()
	{
		int arr[] = {89,34,67,90,54,32,21,9,0,56,78,-1,58};
		int min=arr[0];
		
		for(int i=1;i<arr.length;i++)
		{
			if(arr[i]<min)
			{
				min=arr[i];
			}
		}
		System.out.println("Minimum "+min);
		
		int max=arr[0];
		for(int j=0;j<arr.length;j++)
		{
			if(arr[j]>max)
			{
				max=arr[j];
			}
		}
		System.out.println("Maximum "+max);
	}
	
	@Test
	public void finding_duplicates_in_array()
	{
		int arr[] = {56,78,90,45,67,56,90,78,90,45,12};
		
		ArrayList<Integer> list= new ArrayList<Integer>();
		for(int i=0; i<arr.length-1; i++)
		{
			for(int j=i+1; j<arr.length; j++)
			{
				if(arr[i]==arr[j])
				{
					if(!list.contains(arr[i]))
					list.add(arr[i]);
				}
			}
		}
		
		System.out.println("Duplicates in Array "+list);
	}
	
	@Test
	public void factorial_without_recursion()
	{
		int num=5;
		int res=1;
		for(int i=1;i<=num;i++)
		{
			res=res*i;
		}
		System.out.println("factorial "+res);
	}
	
	@Test
	public void fibonacci_series()
	{
		int a=1;
		int b=1;
		int c;
		
		System.out.println("Enter length for fibonacci series ::> ");
		Scanner sc = new Scanner(System.in);
		int length = sc.nextInt();
		for(int i=1;i<=length;i++)
		{
			System.out.println(a);
			c=a+b;
			a=b;
			b=c;
		}
	}
	
	@Test
	public void vowels_in_string()
	{
		String str = "sdfahkeklinmomnu";
		
		char arr[] = str.toLowerCase().toCharArray();
		
		for(int i=0; i<arr.length; i++)
		{
			if(arr[i]=='a' || arr[i] =='e' || arr[i] =='o' || arr[i]=='i' || arr[i]=='u')
			{
				System.out.println(arr[i]);
			}
		}
	}
}
