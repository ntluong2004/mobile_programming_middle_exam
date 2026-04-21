package com.mobile_programming.midle_exam.repository;

import com.mobile_programming.midle_exam.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IOrderRepository extends JpaRepository<OrderEntity, Integer> {
    @Query("SELECT o FROM OrderEntity o WHERE LOWER(o.customer_name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<OrderEntity> searchByName(@Param("name") String name);
}
