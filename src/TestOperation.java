import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestOperation {


	@BeforeEach
	void setUp() throws Exception {
	}


	@Test
	void testAdd() {
		Calculator c1 = new Calculator(5, 3);
		assertEquals(8, c1.addNumber());
	}


	@Test
	void testSubtract() {
		Calculator c1 = new Calculator(5, 3);
		assertEquals(2, c1.subNumer()); // แก้ชื่อเมธอดให้ตรงกับใน Calculator.java
	}


	@Test
	void testMultiply() {
		Calculator c1 = new Calculator(5, 3);
		assertEquals(15, c1.mulNumer()); // แก้ชื่อเมธอดให้ตรงกับใน Calculator.java
	}
}
