package com.nt;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.entity.Address;
import com.nt.entity.Employee;
import com.nt.repo.AddressRepo;
import com.nt.repo.EmployeeRepo;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);

		// get repository class obj
		EmployeeRepo empRepo = context.getBean(EmployeeRepo.class);
		AddressRepo addrRepo = context.getBean(AddressRepo.class);

		/*    	Address a1 = new Address();
				a1.setAddrId(101);
				a1.setCity("Bhadrak");
				a1.setState("Odisha");
				a1.setType("Permanent");
				
				Address a2 = new Address();
				a2.setAddrId(102);
				a2.setCity("Bengaluru");
				a2.setState("Karnataka");
				a2.setType("Present");
				
				Employee e= new Employee();
				e.setEmpId(201);
				e.setEmpName("Raja");
				e.setEmpSalary(10000.00);
				
				// asociating emp obj to address data
				a1.setEmp(e);
				a2.setEmp(e);
				
				List<Address> addressList = Arrays.asList(a1, a2);
				
				// associating address obj to emp data 
				e.setAddr(addressList);
		
				empRepo.save(e);  */

//		empRepo.findById(201);

//		empRepo.deleteById(201);

//		addrRepo.findById(101);

//		addrRepo.deleteById(102);

		Optional<Employee> emp = empRepo.findById(201);
		if (emp.isPresent()) {
			List<Address> addr = emp.get().getAddr();
			Address address = addr.get(0);
			address.setEmp(null);
			addrRepo.save(address);
			addrRepo.delete(address);
		}
	}

}
