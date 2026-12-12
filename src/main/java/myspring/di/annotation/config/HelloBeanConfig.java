package myspring.di.annotation.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

// @Configuration를 사용해 XML을 대신한다.
// @Configuration은 XML처럼 설정 역할을 하는 클래스입니다. 라는 뜻임
@Configuration
// <context:component-scan base-package="myspring.di.annotation" />
@ComponentScan(basePackages = {"myspring.di.annotation"})

// <context:property-placeholder location="classpath:values.properties" />
@PropertySource(value = "classpath:values.properties")
public class HelloBeanConfig {

}