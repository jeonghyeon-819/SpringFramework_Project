package myspring.di.xml;

// Assertions 클래스의 모든 static 메서드를 임포트 한다
// 기본 : import org.junit.jupiter.api.Assertions;
// 이렇게 만들어두면 앞에 AsserSame을 생략할 수 있음 
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.GenericXmlApplicationContext;

public class HelloBeanJunitTest {
	BeanFactory factory;
	
	// @BeforeEach는 각 테스트 메서드 별로 BeforeEach가 계속 새로 호출된다.
	@BeforeEach
	void container() {
		// 1. Bean Container 객체생성
		// BeanFactory factory; 에서 BeanFactory를 써줬기 때문에
		// BeanFactory factory = new GenericXmlApplicationContext("classpath:spring-beans.xml");에서 BeanFactory 생략
		factory = new GenericXmlApplicationContext("classpath:spring-beans.xml");		
	}
	
	// @Test 를 꼭 붙여줘야 함
	@Test
	void hello() {
		
		// 2. Hello Bean을 Container 에게 요청하기 Bean의 id를 기준으로 Bean을 요청하기
		// factory.getBean("hello")가 object이기에 앞에 (Hello)를 넣어줘야 한다.
		Hello helloById = (Hello)factory.getBean("hello");
		// 2-1 Hello Bean을 Container 에게 요청하기 Bean의 id와 Type을 기준으로 Bean을 요청하기
		// 아이디와 함께 타입을 정해줬기에 바로 받을 수 있다.
		Hello helloByType = factory.getBean("hello", Hello.class);
		
		// 2개의 Hello Bean의 주소비교
		System.out.println(helloById == helloByType);
		
		// assertSame() 메서드 사용해서 주소 비교
		assertSame(helloById, helloByType);
		
		// setName() Injection을 검증하기 - 값 비교
		assertEquals("Hello 스프링", helloByType.sayHello());
		
		// setPrinter() Injection을 검증하기
		// 검증하기 첫 단계는 헬로우의 프린트 메서드를 부르는 것.
		helloByType.print();
		
		//3. StringPrinter Bean을 요청하기
		Printer printer = factory.getBean("strPrinter", Printer.class);
		
		assertEquals("Hello 스프링", printer.toString());
		
	}
	
}