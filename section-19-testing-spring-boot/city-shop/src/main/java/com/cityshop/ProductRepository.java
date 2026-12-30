package com.cityshop;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository
        extends JpaRepository<Product, Integer> {
    List<Product> findByNameContainingIgnoreCaseAndPriceLessThanEqualOrderByPriceAsc(
            String word, int max);

    List<Product> findTop2ByOrderByPriceAsc();

    @Query("SELECT p FROM Product p ORDER BY LOWER(p.name) ASC")
    List<Product> findAllByOrderByNameAsc();

    @Query("""
            select new com.cityshop.PriceTag(p.name, p.price)
            from Product p
            where p.price between :from and :to
            """)
    List<PriceTag> findPriceTags(
            @Param("from") int from, @Param("to") int to);
}
