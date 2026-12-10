package com.comcast.hrm.generic.webDriverUtility;

import java.util.Random;

public class JavaUtility {
	
	public int getRandomNumber() {
		Random rand=new Random();
		int random=rand.nextInt(5000);
		return random;
	}
}
