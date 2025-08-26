package com.atul.services;

import com.atul.entity.ProductDTO;
import com.atul.entity.UserDTO;
import java.util.*;

public interface ProductService {

    String registration(UserDTO userDTO);

    List<UserDTO> login(String email, String password);

    String insertProduct(ProductDTO productDTO);

    List<ProductDTO> productGets();

    void delete(Long id);

    ProductDTO update(Long id);

    void updateShow(Long id, String productName, String productDes);

}
