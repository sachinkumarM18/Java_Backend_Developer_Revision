package com.beanLifeCycle.pojo;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class OrderService implements InitializingBean, DisposableBean {
	public OrderService() {
		System.out.println("1. Costructor Created ....");
	}

	@PostConstruct
	public void postConstruct() {
		System.out.println("4. @PostConstruct ........");
	}

	@Override
	public void afterPropertiesSet() {
		System.out.println("5. After Properties Set...");
	}

	public void customInit() {
		System.out.println("6. Custome Init .....");
	}

	public void work() {
		System.out.println("Bean is Created ....");
	}

	@PreDestroy
	public void preDestroy() {
		System.out.println("8. Pre Destroy...");
	}

	@Override
	public void destroy() {
		System.out.println("9. Destroy .....");
	}

	public void customDestroy() {
		System.out.println("10. Custom Destroy...");
	}
}
