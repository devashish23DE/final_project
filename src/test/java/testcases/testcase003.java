package testcases;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageobject.account_registrationpage;
import pageobject.homepage;

public class testcase003 extends baseclass {
	
	@Test(groups="regression")
	public void verify_account_registration()
	{
		logger.info("new test case start");
		
		try {
			homepage hp = new homepage(driver);
			
			logger.info("click on my account");
			hp.clickMyAccount();
			
			logger.info("click on register");
			hp.clickRegister();
			
			account_registrationpage regpage = new account_registrationpage(driver);
			
			regpage.setFirstName(randomeString().toUpperCase());
			regpage.setLastName(randomeString().toUpperCase());
			regpage.setEmail(randomeString()+"@gmail.com");
			regpage.setTelephone(randomeNumber());
			
			String password = randomAlphaNumeric();
			
			regpage.setPassword(password);
			regpage.setConfirmPassword(password);
			
			regpage.setPrivacyPolicy();
			regpage.clickContinue();
			
			String confmsg = regpage.getConfirmationMsg();
			
			AssertJUnit.assertEquals(confmsg, "Your Account Has Been Created!");
		}
		catch (Exception e) {
			logger.error("test failed");
			logger.debug("debug fail");
			AssertJUnit.fail();
		}
	}
}