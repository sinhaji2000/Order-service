package org.example.orderservice.client;


import org.example.orderservice.dto.ProductDTO;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ProductServiceClient {

    private final RestTemplateBuilder restTemplateBuilder;
    public ProductServiceClient(RestTemplateBuilder restTemplateBuilder) {
        this.restTemplateBuilder = restTemplateBuilder;
    }

    public ProductDTO getProductById(Long id){

        if (id == null) {
            throw new IllegalArgumentException("Product id is null when calling ProductServiceClient.getProductById");
        }

        RestTemplate restTemplate = restTemplateBuilder.build();
        String url = "http://localhost:3000/api/products/" + id;


        ResponseEntity<ProductDTO> responseEntity = restTemplate.getForEntity(url, ProductDTO.class);

        return responseEntity.getBody();
    }
}
