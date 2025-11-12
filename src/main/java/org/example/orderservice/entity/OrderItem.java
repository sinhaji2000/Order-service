package org.example.orderservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.*;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
@Table(name="orderItems")
public class OrderItem extends BaseEntity{

    private Long ProductId;
    private int Quantity;
    private double PricePerUnit ;

    private double TotalPrice;

    @ManyToOne
    @JoinColumn(name="order_id")
    private Order order;

}
