package Library;

import java.util.Scanner;

public class Database {

	public static void main(String[] args) {
		
		System.out.println("Welcome to Library Mangement System!\n"
				+"1.Login\n2.New User");
		Scanner s = new Scanner(System.in);
		int n = s.nextInt();
		
		switch (n) {
		case 1: Login ();
		case 2: newuser();
		default:System.out.println("Error");  
	
	}
}
	
	private static void Login() {
		System.out.println("Enter phone number:");
		String phonenumber = s.next();
		System.out.println("Enter email");
		String email = s.next();
	}
	private static void newuser() {
		System.out.println("Enter Name");
		String name = s.next();
		System.out.println("1. Admin\n2. Normal User ");
		int n2 = s.nextInt();
		if(n2 ==1) {
		
		} else {
			
		}
	}
}
