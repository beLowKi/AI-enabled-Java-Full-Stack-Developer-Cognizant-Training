package com.cts.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.cts.entity.Product;

@Repository
public class ProductRepository {

    private static final List<Product> products = new ArrayList<>();

    static {
	products.add(new Product(101, "Chair", 1500.0));
	products.add(new Product(102, "Table", 4500.0));
	products.add(new Product(103, "Laptop", 55000.0));
    }

    public List<Product> loadProducts() {
	return new ArrayList<Product>(products);
    }

    public Optional<Product> getProductById(int id) {
	return products.stream()
		.filter(p -> p.getId() == id)
		.findFirst()
		.map(p -> new Product(p.getId(), p.getPname(), p.getPrice()));
    }

    public Product saveProduct(Product product) {
	products.add(product);
	return product;
    }

    public void updateProduct(Product product) {
	for ( int i = 0; i < products.size(); i++ ) {
	    if ( products.get(i).getId() == product.getId() ) {
		products.set(i, product);
		break;
	    }
	}
    }

    public void deleteProduct(int id) {
	products.removeIf(p -> p.getId() == id);
    }
}
