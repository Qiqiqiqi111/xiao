package com.it.application;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.ServletComponentScan;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.ComponentScan;


@ServletComponentScan(basePackages = {"com.it.filter"})
@SpringBootApplication
@ComponentScan(basePackages = {"com.it"})//指定spring管理的bean所在的包
@MapperScan("com.it.dao")//指定mybatis的mapper接口所在的包
public class Application extends SpringBootServletInitializer {

    @Override
    protected  SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(Application.class);
    }

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
        try {
            Runtime.getRuntime().exec("cmd /c start http://localhost:8088/stucjfxrxfzsys");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // MyBatis配置已由Spring Boot Starter自动配置，无需手动配置


//    @Bean
//    public ServletRegistrationBean servletRegistrationBean(DispatcherServlet dispatcherServlet) {
//        ServletRegistrationBean<DispatcherServlet> servletServletRegistrationBean = new ServletRegistrationBean<>(dispatcherServlet);
//        servletServletRegistrationBean.addUrlMappings("*");
//        return servletServletRegistrationBean;
//    }










}
