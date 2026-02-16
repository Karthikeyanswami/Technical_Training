package Day_3_Java;

import static org.junit.Assert.*;

import org.junit.Test;

public class TestArithmetic {

	Arithmetic ar1 = new Arithmetic();
	
	@Test
	public void testAdd() {
		assertEquals(10,ar1.add(2, 8));
	}

}
