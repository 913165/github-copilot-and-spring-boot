package com.cityshop;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CustomerRepository
        extends JpaRepository<Customer, Integer> {
    @Query("""
            select distinct c from Customer c
            left join fetch c.orders
            order by c.name
            """)
    List<Customer> findAllWithOrders();
}
