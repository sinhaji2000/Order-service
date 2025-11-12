package org.example.orderservice.dto;

import java.util.List ;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequestDTO {


    private Long userId;
    private List<OrderItemDTO>items ;


}
