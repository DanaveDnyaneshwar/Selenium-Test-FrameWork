package com.oranageHRM.test;

import org.testng.annotations.Test;

import com.oranageHRM.base.BaseClass;
import com.oranageHRM.utility.ExtentManager;

public class DummyClass2 extends BaseClass {

	@Test
	public void dummytest2() {
	//	ExtentManager.startTest("Logo Test");  ----This has been implemented in TestListner Class

		String titile = getDriver().getTitle();
		ExtentManager.logStep("Vrifying the tile : tile is visible ");

		assert titile.equals("OrangeHRM") : " Test failed - title is not matching";

		System.out.println("title match ");
		ExtentManager.logStep("Validattion sucesful");

	}
}
