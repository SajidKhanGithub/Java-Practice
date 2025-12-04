package in.nareshit.raghu.model;

import java.util.List;

import lombok.Data;

@Data
public class Employee {
	
	private Integer empId;
	private String empName;
	private Double empSal;
	private String empGen;
	private String empPrj;
	private String empAddr;
	private List<String> empLang;
	private String empDoj;
	private List<String> empBrnch;

}
