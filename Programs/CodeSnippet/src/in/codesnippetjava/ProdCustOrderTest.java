package in.codesnippetjava;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ProdCustOrderTest {

	public static void main(String[] args) {
		Product p1 = new Product(1L, "baby", "Toys", 100.0);
		Product p2 = new Product(2L, " James Bond", "Books", 150.0);
		Product p3 = new Product(3L, "car1", "Baby", 106.0);
		Product p4 = new Product(4L, "carBook", "Books", 300.0);
		Product p5 = new Product(5L, "car2", "Baby", 200.0);

		List<Product> prodlist = new ArrayList<>();
		prodlist.add(p1);
		prodlist.add(p2);
		prodlist.add(p3);
		prodlist.add(p4);
		prodlist.add(p5);

		Customer c1 = new Customer(1L, "Mahesh", 1);
		Customer c2 = new Customer(2L, "Rajesh", 2);

		Order o1 = new Order(1L, "confirm", LocalDate.of(2021, 03, 15), LocalDate.now(), prodlist, c1);
		Order o2 = new Order(2L, "pending", LocalDate.of(2021, 02, 02), LocalDate.now(), prodlist, c2);
		Order o3 = new Order(3L, "pending", LocalDate.of(2021, 02, 04), LocalDate.now(), Arrays.asList(p1, p2), c1);
		
		List<Order> ordersList = Arrays.asList(o1, o2, o3);
		
		System.out.println("Filter products with 'Books' category and price > 100");
		prodlist.stream()
        .filter(prod -> 
            "Books".equalsIgnoreCase(prod.getCategory()) && 
            prod.getPrice() > 100
        )
        .collect(Collectors.toList())
        .forEach(System.out::println);
		System.out.println("----------------------------------");
		
		System.out.println("List of orders with products belong to category 'Baby'");
		ordersList.stream().filter(
				order -> order.getProductsList()
				.stream().anyMatch(
						prod -> prod.getCategory()
						.equals("Baby")))
		.collect(Collectors.toList()).forEach(System.out::println);
		System.out.println("----------------------------------");
		
		System.out.println("List of products with category as 'Toys' and then apply 10% discount");
		prodlist.stream().filter(
				prod -> prod.getCategory()
				.equals("Toys")
				)
		.map(
				prod -> prod.getPrice() - 0.1 * prod.getPrice())
		.forEach(System.out::println);
		System.out.println("----------------------------------");
		
		System.out.println("Obtain a list of products ordered by customer of tier 2 between 01-Feb-2021 and 01-Apr-2021");
		ordersList.stream().
		filter(
				order -> order.getCustomer().getTier().equals(2))
		.filter(
				order -> order.getOrderDate()
				.isAfter(LocalDate.parse("2021-02-01")) && order.getOrderDate()
				.isBefore(LocalDate.parse("2021-04-01")))
		.map(order -> order.getProductsList())
		.collect(Collectors.toList()).forEach(System.out::println);
		System.out.println("----------------------------------");
		
		System.out.println("Find Cheapest product for category = 'Books'");
/*		Product product = prodlist.stream().filter(
				prod -> prod.getCategory().equals("Books"))
		.min(Comparator.comparing(Product::getPrice)).get();
		System.out.println(product); */
		
		//alternative
		Product product = prodlist.stream()
			    .filter(prod -> "Books".equals(prod.getCategory()))
			    .sorted(Comparator.comparing(Product::getPrice))
			    .findFirst()
			    .orElse(null); 
		System.out.println(product); 	
		System.out.println("--------------------");
	
		System.out.println("Get the 3 most recent placed order");
		ordersList.stream().sorted(Comparator.comparing(
				Order::getOrderDate
				)
				.reversed()).limit(3)
		.collect(Collectors.toList()).forEach(System.out::println);
		System.out.println("--------------------");
	
		System.out.println("Get list of orders which were ordered on 15 March-2021 \r\n"
				+ "    Log the order records to console and return its products list.");
	}
	

}
