package com.atul.test;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletRegistration;

import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import com.atul.configuration.ProductAppConfig;

public class App implements WebApplicationInitializer {

    @Override
    public void onStartup(ServletContext servletContext) throws ServletException {

        AnnotationConfigWebApplicationContext wContext = new AnnotationConfigWebApplicationContext();
        wContext.register(ProductAppConfig.class);

        DispatcherServlet servlet = new DispatcherServlet(wContext);
        ServletRegistration.Dynamic dynamic = servletContext.addServlet("dispatcher", servlet);

        dynamic.setLoadOnStartup(1);
        dynamic.addMapping("/");

    }

}
