package arrayloops;

public class Counting {

	public static void main(String[] args) {
		int [] numbers= {-1,1,-2,0,2,5,-9,-10,0};
		int pc=0,nc=0,zc=0;
		for(int num:numbers)
		{
			if(num==0)
			{
				zc++;
			}
			else if(num>0)
			{
				pc++;
			}
			else
			{
				nc++;
			}
		}
		System.out.println("Positive numbers: "+pc);
		System.out.println("Negative numbers: "+nc);
		System.out.println("Zero: "+zc);
	

	}

}
