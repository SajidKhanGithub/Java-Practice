package in.sajid.demo;

public class Address1 {
	
	private String streetName;
    private String place;
    private int pincode;
    
	public Address1(String streetName, String place, int pincode) {
		super();
		this.streetName = streetName;
		this.place = place;
		this.pincode = pincode;
	}

	public String getStreetName() {
		return streetName;
	}

	public String getPlace() {
		return place;
	}

	public int getPincode() {
		return pincode;
	}
    
    
}
