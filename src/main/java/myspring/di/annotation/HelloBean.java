package myspring.di.annotation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/*
 * 전략2 ( 어노테이션 + XML 같이 사용하는 방식 )
 * Setter Injection 
 * - 변수별로 각각 주입 받는 방식
 */

// @Component <=> <bean></bean>
@Component
public class HelloBean {
	
	// @Value <=> <property name="name" value="어노테이션" />
	@Value("${app.setter.name}") //어노테이션
	String name;
	
	// @Autowired <=> <property name="printer" ref="stringPrinter" />
	// 지금 @Autowired를 쓸 때 클래스가 2개이기 때문에 지목을 해줘야 한다.
	// @Qualifier를 같이 쓰거나, 리소스를 같이 사용하면 된다.
	@Autowired
	@Qualifier("stringPrinter")
	PrinterBean printer;
	
	@Value("#{'${app.namelist}'.split(',')}") //Java,SpringFW,SpringBoot
	List<String> names;

	public HelloBean() {
		System.out.println(this.getClass().getName() + " 기본생성자 호출됨!");
	}

	public List<String> getNames() {
		return this.names;
	}

	public void setNames(List<String> list) {
		this.names = list;
	}

	public String sayHello() {
		return "Hello " + name;
	}

	public void print() {
		this.printer.print(sayHello());
	}

}