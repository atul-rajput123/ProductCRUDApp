package com.atul.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.atul.dao.ProductDAO;
import com.atul.entity.ProductBO;
import com.atul.entity.ProductDTO;
import com.atul.entity.UserBO;
import com.atul.entity.UserDTO;
import java.util.*;

@Service
public class ProductServiceImp implements ProductService {

    @Autowired
    ProductDAO productDAO;

    public String registration(UserDTO userDTO) {

        UserBO userBO = new UserBO();
        userBO.setuName(userDTO.getuName());
        userBO.setContact(userDTO.getContact());
        userBO.setEmail(userDTO.getEmail());
        userBO.setPassword(userDTO.getPassword());

        try {
            userBO.setPhoto(userDTO.getPhoto().getBytes());
        } catch (Exception e) {
            e.printStackTrace();
        }

        String id = "" + userBO.getuName().charAt(0) + userDTO.getContact();
        userBO.setId(id);
        productDAO.registration(userBO);

        return "";
    }

    @Override
    public List<UserDTO> login(String email, String password) {

        List<UserBO> result = productDAO.login(email, password);
        List<UserDTO> result1 = new ArrayList<>();
        UserDTO dto = new UserDTO();
        for (UserBO s : result) {
            dto.setContact(s.getContact());
            dto.setEmail(s.getEmail());
            dto.setPassword(s.getPassword());
            dto.setuName(s.getuName());
            result1.add(dto);
        }
        return result1;

    }

    @Override
    public String insertProduct(ProductDTO productDTO) {
        ProductBO bo = new ProductBO();
        bo.setProductDes(productDTO.getProductDes());
        bo.setProductName(productDTO.getProductName());
        return productDAO.productInsert(bo);

    }

    @Override
    public List<ProductDTO> productGets() {
        List<ProductBO> productBOs = productDAO.productGets();
        List<ProductDTO> productDTOs = new ArrayList<>();
        for (ProductBO bo : productBOs) {
            ProductDTO dto = new ProductDTO();
            dto.setProductDes(bo.getProductDes());
            dto.setProductName(bo.getProductName());
            dto.setId(bo.getProductId());
            productDTOs.add(dto);
        }
        return productDTOs;
    }

    @Override
    public void delete(Long id) {
        productDAO.delete(id);
    }

    @Override
    public ProductDTO update(Long id) {
        ProductBO bo = productDAO.update(id);
        ProductDTO dto = new ProductDTO();
        dto.setId(bo.getProductId());
        dto.setProductName(bo.getProductName());
        dto.setProductDes(bo.getProductDes());
        return dto;
    }

    @Override
    public void updateShow(Long id, String productName, String productDes) {
        ProductBO bo = new ProductBO();
        bo.setProductId(id);
        bo.setProductDes(productDes);
        bo.setProductName(productName);
        productDAO.updateShow(bo);
    }

}
