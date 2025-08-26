package com.atul.dao;

import java.util.List;

import com.atul.entity.ProductBO;
import com.atul.entity.UserBO;

public interface ProductDAO {

    boolean registration(UserBO userBO);

    List<UserBO> login(String email, String password);

    String productInsert(ProductBO productBO);

    List<ProductBO> productGets();

    // Long update(Long id);

    void delete(Long id);

    ProductBO update(Long id);

    void updateShow(ProductBO productBO);

}
