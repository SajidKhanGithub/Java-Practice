package in.sajid.test;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer.Alphanumeric;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

@DisplayName("TESTING EMPLOYEE TEST")
public class TestEmployee {
	
	@Test
	@DisplayName("TESTING SAVE METHOD")
	public void testSave() {
		System.out.println("HELLO-SAVE");
	}
	
	@Test
	@DisplayName("TESTING UPDATE METHOD")
	@Disabled
	public void testUpdate() {
		System.out.println("HELLO-UPDATE");
	}
}
