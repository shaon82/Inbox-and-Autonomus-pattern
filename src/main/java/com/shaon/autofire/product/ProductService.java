package com.shaon.autofire.product;

import org.springframework.stereotype.Service;

@Service
public class ProductService {



  public void save(ProductDto dto) {

    System.out.println("Saving product: " + dto.getName() + ", " + dto.getDescription() + ", " + dto.getPrice());
    System.out.println("Product saved successfully!");
  }

}
