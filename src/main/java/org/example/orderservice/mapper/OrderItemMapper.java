package org.example.orderservice.mapper;

import org.example.orderservice.dto.OrderItemDTO;
import org.example.orderservice.entity.Order;
import org.example.orderservice.entity.OrderItem;

public class OrderItemMapper {

    public static OrderItem OrderItemRequestDTOtoOrderItemEntity(OrderItemDTO itemDTO , Order order , double pricePerUnit , double totalPrice){

            return OrderItem.builder()
                    .productId(itemDTO.getProductId())
                    .quantity(itemDTO.getQuantity())
                    .pricePerUnit(pricePerUnit)
                    .totalPrice(totalPrice)
                    .order(order)
                    .build();
    }
}
