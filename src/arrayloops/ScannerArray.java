package arrayloops;

import java.util.Scanner;

public class ScannerArray {
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		try
		{
		System.out.println("Enter array size");
		int size=sc.nextInt();
		int[] numbers=new int[size];
		System.out.println("Enter array elements");
		for(int i=0;i<size;i++)
		{
			numbers[i]=sc.nextInt();
		}
		System.out.println("Enter the index ");
		int index=sc.nextInt();
		System.out.println("Element at index "+index +" is "+numbers[index]);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}

}
