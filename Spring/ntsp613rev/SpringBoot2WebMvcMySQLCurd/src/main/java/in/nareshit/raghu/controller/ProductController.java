package in.nareshit.raghu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import in.nareshit.raghu.model.Product;
import in.nareshit.raghu.service.IProductService;

@Controller
@RequestMapping("/product")
public class ProductController {
	
	@Autowired
	private IProductService service;
	
	//1. show Register page
	// product/register
	
	@GetMapping("/register")
	public String showReg() {
		return "ProductRegister";
	}
	
	//2. on click submit button
	/*
	 * Read form data as ModelAttribute
	 * save in database using service.save(p)
	 * return message to UI(ProductRegister page)
	 * 
	 * */
	
	@PostMapping("/save")
	public String saveProd(
			@ModelAttribute Product product,
			Model model
			) 
	{
		Integer id = service.saveProduct(product);
		model.addAttribute("message", "SAVED WITH ID"+id);
		return "ProductRegister";
	}
	
	//3. Display all rows in the UI
	/**
	 * If we enter URL : /product/all in browser
	 * then get all rows as List from Database
	 * send to UI using Model memory.
	 * 
	 */
	@GetMapping("/all")
	public String getAll(Model model) {
		List<Product> list = service.getAllProducts();
		model.addAttribute("list", list);
		return "ProductData";
	}

}
