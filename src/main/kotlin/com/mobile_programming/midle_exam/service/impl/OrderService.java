package com.mobile_programming.midle_exam.service.impl;

import com.mobile_programming.midle_exam.entity.OrderEntity;
import com.mobile_programming.midle_exam.repository.IOrderRepository;
import com.mobile_programming.midle_exam.service.IOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrderService implements IOrderService {

    @Autowired
    private IOrderRepository orderRepository;

    @Override
    public List<OrderEntity> findAll() {
        return orderRepository.findAll();
    }

    @Override
    public OrderEntity findById(Integer id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
    }

    @Override
    @Transactional
    public OrderEntity save(OrderEntity orderEntity) {
        return orderRepository.save(orderEntity);
    }

    @Override
    @Transactional
    public OrderEntity update(Integer id, OrderEntity orderEntityDetails) {
        OrderEntity existingOrderEntity = findById(id);
        existingOrderEntity.setCustomer_name(orderEntityDetails.getCustomer_name());
        existingOrderEntity.setPhone_number(orderEntityDetails.getPhone_number());
        existingOrderEntity.setTotal_price(orderEntityDetails.getTotal_price());
        existingOrderEntity.setStatus(orderEntityDetails.getStatus());
        return orderRepository.save(existingOrderEntity);
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        OrderEntity orderEntity = findById(id);
        orderRepository.delete(orderEntity);
    }

    @Override
    public List<OrderEntity> searchByName(String name) {
        return orderRepository.searchByName(name);
    }
}