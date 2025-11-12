package org.example.orderservice.service;


import org.example.orderservice.dto.CreateOrderResponseDTO;
import org.example.orderservice.dto.OrderRequestDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;


@Service
public interface IOrderService {

    public CreateOrderResponseDTO createOrder(OrderRequestDTO orderRequestDTO);
}
