package in.sajid.demo;

public class Address {
	int aid;
	private final String street;

	public Address(int aid, String street) {
		this.aid = aid;
		this.street = street;
	}

	public int getAid() {
		return aid;
	}

	public String getStreet() {
		return street;
	}

	@Override
	public String toString() {
		return "Address [aid=" + aid + ", street=" + street + "]";
	}

}
