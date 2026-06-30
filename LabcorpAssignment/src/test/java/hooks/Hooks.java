package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.DriverFactory;

public class Hooks {
	
	@Before
	public static void setUp() 
	{
		DriverFactory.getDriver();
	}
	
	@After
	public static void tearDown() 
	{
		DriverFactory.quitDriver();
	}

}
