package in.nareshit.raghu.service.impl;

import java.util.Collections;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.nareshit.raghu.model.Product;
import in.nareshit.raghu.repo.ProductRepository;
import in.nareshit.raghu.service.IProductService;

@Service
public class ProductServiceImpl implements IProductService {
	
	@Autowired
	private ProductRepository repo;

	@Override
	@Transactional
	public Integer saveProduct(Product p) {

		//calculations
		var cost = p.getProdCost();
		
		var disc = cost * 12/100.0;
		var gst = cost * 8/100.0;
		
		p.setProdGst(gst);
		p.setProdDiscount(disc);
		
		return repo.save(p).getProdId();
	}

	@Override
	public List<Product> getAllProducts() {
		List<Product> list = repo.findAll();
		Collections.sort(list,(o1, o2) ->o2.getProdId() - o1.getProdId());
		return list;
	}

}
