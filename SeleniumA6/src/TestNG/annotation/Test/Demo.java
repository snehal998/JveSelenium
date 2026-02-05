package TestNG.annotation.Test;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo {
@Test
public void test() //non static method
{
	Reporter.log("test case 1 executed", true);
}

@Test
public void m1()
{
	Reporter.log("test case 2 executed", true);
}

@Test
public void m2()
{
	Reporter.log("test case 3 executed", true);
}
}
//it will execute and give priority according to ASCII value by default priority 0
