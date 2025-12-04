package in.nareshit.raghu.model;

import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OrderColumn;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "stdtab")
public class Student {
	
	@Id
	@Column(name = "sid")
	private Integer stdId;
	@Column(name = "sname")
	private String stdName;
	@Column(name = "sfee")
	private Double stdFee;
	
	@ElementCollection
	@CollectionTable(name="stdmrks", // collection table name
	joinColumns = @JoinColumn(name="sid") // key column
	)
	@OrderColumn(name="pos") //index column
	@Column(name="mrks") //element column
	private List<Integer> marks;

}
