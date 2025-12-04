package in.sajid.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import in.sajid.service.Message;

public class TestMessage {
	// Declare variables
	private Message msg;
	private String expected;
	private String actual;
	
	// provide initial data
	@BeforeEach
	public void setUp() {
		msg = new Message();
		expected="Welcome to :SAM";
		actual="";
	}
	
	// perform unit test
	@Test
	public void testShowMsg() {
		actual=msg.showMsg("SAM");
		assertEquals(expected, actual,"Data missmatched");
	}
	
	// clear memory
	@AfterEach
	public void clean() {
		msg = null;
		expected = actual = null;
	}

}
