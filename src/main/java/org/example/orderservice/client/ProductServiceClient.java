package org.example.orderservice.client;


import org.example.orderservice.dto.ProductDTO;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ProductServiceClient {

    private final RestTemplate restTemplate;
    public ProductServiceClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public ProductDTO getProductById(Long id){

        if (id == null) {
            throw new IllegalArgumentException("Product id is null when calling ProductServiceClient.getProductById");
        }


        String url = "http://ECOM/api/products/" + id;


        ResponseEntity<ProductDTO> responseEntity = restTemplate.getForEntity(url, ProductDTO.class);

        return responseEntity.getBody();
    }
}
