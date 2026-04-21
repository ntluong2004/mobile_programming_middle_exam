package com.mobile_programming.midle_exam.service;

import com.mobile_programming.midle_exam.entity.OrderEntity;

import java.util.List;

public interface IOrderService {
    List<OrderEntity> findAll();
    OrderEntity findById(Integer id);
    OrderEntity save(OrderEntity orderEntity);
    OrderEntity update(Integer id, OrderEntity orderEntity);
    void delete(Integer id);
    List<OrderEntity> searchByName(String name);
}
