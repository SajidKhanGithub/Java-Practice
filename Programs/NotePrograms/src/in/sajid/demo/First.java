package in.sajid.demo;

public class First {

	public static void main(String[] args) {
		Address myAdd = new Address(179, "Maihill");
		Student st = new Student(99, "Manoj", myAdd);
		System.out.println(st.toString());
		myAdd.aid = 2376;
		System.out.println(st);
		System.out.println("***************");
		Address pAdd = st.getAdd();
		// Here modified address instance then how we can make immutable.
		pAdd.aid = 788;
		System.out.println(st);

	}

}
