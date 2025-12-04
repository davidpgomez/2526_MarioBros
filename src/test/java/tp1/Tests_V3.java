package tp1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class Tests_V3 extends Tests {
	public Tests_V3() {
		super("pr3");
	}
	
	@Test
	public void test00() { testN(0); }
	@Test
	public void test01() { testN(1); }
	@Test
	public void test02() { testN(2); }
	@Test
	public void test03() { testN(3); }
	@Test
	public void test04() { testN(4); }
	@Test
	public void test05() { testN(5); }
	@Test
	public void test06() { testN(6); }
	@Test
	public void test07() { testN(7); }
	@Test
	public void test08() { testN(8); }
	@Test
	public void test09() { testN(9); }
	@Test
	public void test10() { testN(10); }
	@Test
	public void test11() { testN(11); }
	@Test
	public void test12() { testN(12); }
	@Test
	public void test13() { testN(13); }
	@Test
	public void test14() { testN(14); }
	@Test
    @DisplayName("OPTIONAL test! (Mario's consistent behaviour)")
	public void testOPTIONAL() { testN(15); }
}
