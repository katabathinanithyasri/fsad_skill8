package com.klu;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long>{

	//by category
	List<Product> findByCategory(String category);
	//by category and price
	List<Product> findByCategoryAndPriceGreaterThan(String category, double price);
	//by price range
	List<Product> findByPriceBetween(long min, long max);
//by cateogry or name
    List<Product> findByCategoryOrName(String category, String name);
    // by name like
    List<Product> findByNameLike(String pattern);
//by price
    List<Product> findByPriceGreaterThan(double price);
//counting by category
    long countByCategory(String category);
//whether it exists
    boolean existsByName(String name);
//for exception handling
    Optional<Product> findByName(String name);
    // ---------------- deleteBy ----------------
    @Transactional
    void deleteByName(String name);

    // ---------------- JPQL ----------------
    @Query("SELECT p FROM Product p ORDER BY p.price ASC")
    List<Product> sortByPrice();

}
