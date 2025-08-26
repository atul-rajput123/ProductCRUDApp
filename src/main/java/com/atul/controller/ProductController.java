package com.atul.controller;

import org.springframework.ui.Model;

import com.atul.entity.ProductVO;
import com.atul.entity.User;

public interface ProductController {
    public String registration(User user);

    public String login(String email, String password);

    String insert(ProductVO productVO);

    String delete(Long id);

    String update(Long id, Model model);

    String updateShow(Long id, String productName, String productDes);
}
