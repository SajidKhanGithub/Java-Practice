package in.nareshit.raghu.service;

import java.util.List;

import in.nareshit.raghu.model.Product;

public interface IProductService {
	
	public Integer saveProduct(Product p);
	
	public List<Product> getAllProducts();

}
