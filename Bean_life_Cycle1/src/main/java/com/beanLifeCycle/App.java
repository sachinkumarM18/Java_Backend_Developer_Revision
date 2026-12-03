package com.beanLifeCycle;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.beanLifeCycle.config.SpringConfig;
import com.beanLifeCycle.pojo.OrderService;

public class App 
{
    public static void main( String[] args )
    {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);
       OrderService orderService = context.getBean(OrderService.class);
       orderService.work();
       context.close();
    }
}
