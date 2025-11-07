package keralapropertytest;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import keralapropertybase.Keralapropertybase;



public class Keralapropertytest extends Keralapropertybase {

	
	@Test
	
	public void KeralapropertyTest2() throws Exception {
		a.sendvalues("nandhuzzsuresh@gmail.com", "Nandhu@1234");
		a.loginclick();
		Thread.sleep(3000);
		a.loginvalidation();;
		a.Addproperty();
		a.drop1();
		a.drop2();
		a.propertylabel();
		a.drop3();
		a.Expectedprice();
		a.Bed();
		a.Bath();
		a.district();
		Thread.sleep(1000);
		a.Location();
		a.Address();
		a.Label();
		a.summary();
	}



}
