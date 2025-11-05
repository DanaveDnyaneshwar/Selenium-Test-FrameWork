package com.oranageHRM.utility;

import org.apache.logging.log4j.LogManager;

import org.apache.logging.log4j.Logger;

public class LoggerManager {
	
	//this methid returns a logger instance for the provided class
public static Logger getLogger(Class<?> clazz) {
	
return	 LogManager.getLogger();
	
	
}
}
