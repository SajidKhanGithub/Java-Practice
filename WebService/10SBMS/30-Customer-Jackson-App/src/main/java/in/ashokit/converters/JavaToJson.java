package in.ashokit.converters;

import java.io.File;

import com.fasterxml.jackson.databind.ObjectMapper;

import in.ashokit.bindings.Address;
import in.ashokit.bindings.Customer;
import in.ashokit.bindings.InsurancePolicy;

public class JavaToJson {
	public static void main(String[] args) throws Exception{
		InsurancePolicy policy = 
				new InsurancePolicy("Jeevan Anannd", "20-May-2010", "20-May-2020", 50000.00);
		
		Address address = new Address("BDK", "Odisha", "India");
		
		Customer customer = new Customer(101, "Ramesh", "ramesh@gmail.com", 25, policy, address); //policy is passing as object
		
		//converting customer data to json
		ObjectMapper mapper = new ObjectMapper();
		mapper.writeValue(new File("customer.json"), customer);
		System.out.println("-----------Object converted to Json sucessfully------------");
	}

}
