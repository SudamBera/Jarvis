package com.jarvis.errors;

public class invalidBrowserError extends Error{

	
	String browserName;
	
	 public invalidBrowserError( String browserName){
		
		 this.browserName=browserName;
	}
	
	 @Override
	public String getMessage() {
		
		return "invalid browserName :"+browserName;
	}
	
}
