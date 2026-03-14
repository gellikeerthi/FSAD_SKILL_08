package com.klef.skill8.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.klef.skill8.model.Product;
import com.klef.skill8.repository.ProductRepository;
@RestController
@RequestMapping("/products")
public class  ProductController {
@Autowired
ProductRepository repo;
@PostMapping("/add")
public String addProduct(@RequestBody Product p) {
	repo.save(p);
	return "Product Added successfully";
}
@GetMapping("/category/{category}")
public List<Product> getBycategory(@PathVariable String category){
	 return repo.findByCategory(category);
}
@GetMapping("/filter")
public List<Product> filterByPrice(@RequestParam double min,@RequestParam double max){
return repo.findByPriceBetween(min, max);}
@GetMapping("/sorted")
public List<Product> sortedProducts(){
    return repo.sortByPrice();}
@GetMapping("/expensive/{price}")
public List<Product> expensiveProducts(@PathVariable double price){
    return repo.findExpensiveProducts(price);
}
}
