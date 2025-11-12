package org.example.orderservice.mapper;

import org.example.orderservice.dto.OrderItemDTO;
import org.example.orderservice.entity.Order;
import org.example.orderservice.entity.OrderItem;

public class OrderItemMapper {

    public static OrderItem OrderItemRequestDTOtoOrderItemEntity(OrderItemDTO itemDTO , Order order , double pricePerUnit , double totalPrice){

            return OrderItem.builder()
                    .ProductId(itemDTO.getProductId())
                    .Quantity(itemDTO.getQuantity())
                    .PricePerUnit(pricePerUnit)
                    .TotalPrice(totalPrice)
                    .order(order)
                    .build();
    }
}
