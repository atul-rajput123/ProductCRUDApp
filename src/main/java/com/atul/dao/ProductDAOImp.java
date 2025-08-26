package com.atul.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.atul.entity.ProductBO;
import com.atul.entity.UserBO;

import java.util.*;

@Repository
@Transactional
public class ProductDAOImp implements ProductDAO {

    @Autowired
    private HibernateTemplate template;

    @Override
    public boolean registration(UserBO userBO) {

        String id = (String) template.save(userBO);
        return id != null;
    }

    @Override
    public List<UserBO> login(String email, String password) {

        String hql = "from UserBO u where u.email = ?0 and u.password = ?1";
        List<UserBO> result = (List<UserBO>) template.find(hql, email, password);
        return result;

    }

    @Override
    public String productInsert(ProductBO productBO) {
        Long id = (Long) template.save(productBO);
        return "" + id;
    }

    @Override
    public List<ProductBO> productGets() {
        return template.loadAll(ProductBO.class);
    }

    @Override
    public void delete(Long id) {

        ProductBO bo = template.get(ProductBO.class, id);
        template.delete(bo);
    }

    @Override
    public ProductBO update(Long id) {
        return template.get(ProductBO.class, id);
    }

    @Override
    public void updateShow(ProductBO productBO) {

        template.update(productBO);

    }

}
