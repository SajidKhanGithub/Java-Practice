package in.sajid.demo;

final public class Student {
	private final int sid;
	private final String name;
	private final Address add;

	public Student(int sid, String name, Address add) {
		super();
		this.sid = sid;
		this.name = name;
		this.add = add;
	}

	public int getSid() {
		return sid;
	}

	public final String getName() {
		return name;
	}

	@Override
	public String toString() {
		return "Student [add=" + add + ", name=" + name + ", sid=" + sid + "]";
	}

	public Address getAdd() {
		return add;
	}

}
