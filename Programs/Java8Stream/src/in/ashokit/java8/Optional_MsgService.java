package in.ashokit.java8;

import java.util.Optional;
import java.util.Scanner;

public class Optional_MsgService {

	public static void main(String[] args) {
		System.out.println("Enter UserId");
		Scanner sc = new Scanner(System.in);
		int userId = sc.nextInt();

		Optional_User u = new Optional_User();
		
		Optional<String> username = u.getUsername(userId);
		
		if(username.isPresent()) {
			String name = username.get();
//			System.out.println(name.toUpperCase() + ", Hi");
			System.out.println("Hello, "+name.toUpperCase());
		} else {
			System.out.println("No Data Found");
		}

	}

}
