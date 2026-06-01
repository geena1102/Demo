package arrayloops;

import java.util.ArrayList;

public class ArrayListDemo2 {

	public static void main(String[] args) {
		ArrayList <String> cart=new ArrayList();
		cart.add("laptop");
		cart.add("headphone");
		cart.add("monitor");
		cart.add("keyboard");
		System.out.println(cart);
		cart.remove(0);
		System.out.println(cart);
		if(cart.contains("laptop"))
				{
			System.out.println("Laptop is present");
			
				}
		else
		{
			System.out.println("Laptop is not present");
		}
		for(Object a:cart)
		{
			System.out.println(a);
		}



	}

}
