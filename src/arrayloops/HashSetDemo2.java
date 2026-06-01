package arrayloops;

import java.util.HashSet;

public class HashSetDemo2 {

	public static void main(String[] args) {
		HashSet<String> registered_email=new HashSet();
		registered_email.add("abc@gmail.com");
		registered_email.add("qwe@gmail.com");
		registered_email.add("rty@gmail.com");
		registered_email.add("hyj@gmail.com");
		registered_email.add("iol@gmail.com");
		System.out.println(registered_email);
		String ex_email="abc@gmail.com";
		if(registered_email.contains(ex_email))
		{
			System.out.println("Email already registered");
		}
		else
		{
			System.out.println("Email not registered");
		}
		

	}

}
