package com.atul.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.atul.entity.ProductDTO;
import com.atul.entity.ProductVO;
import com.atul.entity.User;
import com.atul.entity.UserDTO;
import com.atul.services.ProductService;

@Controller
public class ProductControllerImp implements ProductController {

    @Autowired
    private ProductService service;

    @RequestMapping("/")
    public String registratio() {
        return "registration";
    }

    @RequestMapping(path = "/registration", method = RequestMethod.GET)
    public String showForm() {
        return "registration";
    }

    @RequestMapping(path = "/login", method = RequestMethod.GET)
    public String showForm1() {
        return "login";
    }

    @Override
    @RequestMapping(path = "/registration", method = RequestMethod.POST)
    public String registration(@ModelAttribute("user") User user) {

        UserDTO dto = new UserDTO();
        dto.setContact(user.getContact());
        dto.setEmail(user.getEmail());
        dto.setPassword(user.getPassword());
        dto.setPhoto(user.getPhoto());
        dto.setuName(user.getuName());
        service.registration(dto);
        return "login";
    }

    @RequestMapping(path = "/home", method = RequestMethod.POST)
    public String login(@RequestParam("email") String email, @RequestParam("password") String password) {

        List<UserDTO> result = service.login(email, password);
        if (!result.isEmpty()) {
            return "redirect:/home";
        }
        return "redirect:/login";
    }

    @RequestMapping("/home")
    public String home(Model model) {
        List<ProductDTO> pDtos = service.productGets();
        model.addAttribute("productslist", pDtos);
        System.out.println(pDtos);
        return "home";
    }

    @RequestMapping("/insert")
    public String showInsert() {
        return "insert";
    }

    @RequestMapping(path = "/insert", method = RequestMethod.POST)
    public String insert(@ModelAttribute("productVO") ProductVO productVO) {

        ProductDTO dto = new ProductDTO();
        dto.setProductName(productVO.getProductName());
        dto.setProductDes(productVO.getProductDes());
        service.insertProduct(dto);
        return "insert";

    }

    @RequestMapping("/update/{id}")
    public String update(@PathVariable("id") Long id, Model model) {

        ProductDTO dto = service.update(id);
        model.addAttribute("productdto", dto);
        return "update";
    }

    @RequestMapping(path = "/update", method = RequestMethod.POST)
    public String updateShow(@RequestParam("id") Long id, @RequestParam("productName") String productName,
            @RequestParam("productDes") String productDsc) {
        service.updateShow(id, productName, productDsc);
        return "redirect:/home";
    }

    @RequestMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        service.delete(id);
        return "redirect:/home";
    }

}
