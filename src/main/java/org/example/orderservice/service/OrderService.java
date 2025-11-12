package org.example.orderservice.service;

import org.example.orderservice.client.ProductServiceClient;
import org.example.orderservice.dto.CreateOrderResponseDTO;
import org.example.orderservice.dto.OrderItemDTO;
import org.example.orderservice.dto.OrderRequestDTO;
import org.example.orderservice.dto.ProductDTO;
import org.example.orderservice.entity.Order;
import org.example.orderservice.entity.OrderItem;
import org.example.orderservice.mapper.OrderItemMapper;
import org.example.orderservice.mapper.OrderMapper;
import org.example.orderservice.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService implements IOrderService {

    private final OrderRepository orderRepository ;
    private final ProductServiceClient productServiceClient;

    public OrderService(OrderRepository orderRepository , ProductServiceClient productServiceClient) {
        this.orderRepository = orderRepository;
        this.productServiceClient = productServiceClient;
    }

    @Override
    public CreateOrderResponseDTO createOrder(OrderRequestDTO orderRequestDTO){

        Order order = OrderMapper.toEntity(orderRequestDTO);
        Order createdOrder = orderRepository.save(order) ;

        List<OrderItem> orderItemList = new ArrayList<>() ;

        for(OrderItemDTO itemDTO : orderRequestDTO.getItems()){

            ProductDTO product = productServiceClient.getProductById(itemDTO.getProductId()) ;
            double pricePerUnit = product.getPrice()  ;
            double totalPrice = pricePerUnit * itemDTO.getQuantity() ;

            OrderItem item =  OrderItemMapper.OrderItemRequestDTOtoOrderItemEntity(
                    itemDTO ,
                    order ,
                    pricePerUnit ,
                    totalPrice

            ) ;

            orderItemList.add(item);
        }

        order.setItems(orderItemList);
        Order createdOrder1 = orderRepository.save(order) ;

        return OrderMapper.toCreateOrderResponseDTO(createdOrder1) ;

    }


}
