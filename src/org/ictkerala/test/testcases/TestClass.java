package org.ictkerala.test.testcases;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestClass {
  @Test(priority=1)  
  public void xc01() {
	  System.out.println("This is testcase 1");
  }
 // @Test(groups= {"sagroup"})
  
  @Test(priority=3)
  public void tc02() {
	  System.out.println("This is testcase 2");
  }
 // @Test(groups= {"sagroup"})
  
  @Test(priority=2)
  public void tc03() {
	  System.out.println("This is testcase 3");
  }
  @BeforeMethod
  public void beforemeth() {
	  System.out.println("This is before method");
  }
  @AfterMethod
  public void aftermethod() {
	  System.out.println("This is after method");
  }
  @BeforeClass
  public void beforeclass(){
	  System.out.println("This is before class");
  }
  @AfterClass
  public void afterclass() {
	  System.out.println("This is after class");
  }
  @BeforeTest
  public void beforetest() {
	  System.out.println("This is before test");
  }
  @AfterTest
  public void aftertest() {
	  System.out.println("This is after test");
  }
}
