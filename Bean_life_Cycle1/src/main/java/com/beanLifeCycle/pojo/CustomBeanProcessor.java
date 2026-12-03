package com.beanLifeCycle.pojo;

import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

@Component
public class CustomBeanProcessor implements BeanPostProcessor {

	@Override
	public Object postProcessBeforeInitialization(Object bean, String beanName) {

		if (beanName.equals("orderService")) {
			System.out.println("3. Before Initialization....");
		}

		return bean;
	}

	@Override
	public Object postProcessAfterInitialization(Object bean, String beanName) {
		if (beanName.equals("orderService")) {
			System.out.println("7. After Initialization .....");
		}

		return bean;
	}
}
