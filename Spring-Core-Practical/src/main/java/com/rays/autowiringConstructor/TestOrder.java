package com.rays.autowiringConstructor;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;

public class TestOrder {

	public static void main(String[] args) {

		BeanFactory factory = new XmlBeanFactory(new ClassPathResource("autowiringConstructor.xml"));

		Order o = factory.getBean("order", Order.class);

		o.order(25);
	}

}
