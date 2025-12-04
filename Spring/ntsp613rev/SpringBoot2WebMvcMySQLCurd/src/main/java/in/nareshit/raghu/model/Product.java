package in.nareshit.raghu.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

import lombok.Data;

@Data
@Entity
public class Product {
	
	@Id
	@GeneratedValue
	private Integer prodId;
	
	// these values will provide by jsp
	private String prodCode;
	private Double prodCost;
	private String prodType;
	private String prodNote;
	
	// these values will be calculated
	private Double prodDiscount;
	private Double prodGst;

}
