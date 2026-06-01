package arrayloops;

public class ReverseArray {

	public static void main(String[] args) {
		int [] num= {10,20,30,40,50};
		
		System.out.println("Before reversing");
		for(int n:num)
		{
			System.out.print(n+ " ");
		}
		System.out.println();
		System.out.println("After reversing");
		
		for(int i=num.length-1;i>=0;i--)
		{
			System.out.print(num[i]+ " ");
		}

	}

}
