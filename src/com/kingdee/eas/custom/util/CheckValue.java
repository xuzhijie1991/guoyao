package com.kingdee.eas.custom.util;

public class CheckValue {

	  public static boolean getValueIsNull(Object key) 
	  {
	      if (key == null || "".equals(key)){
	    	  return true;
	      }else{
	    	  return false;
	      }
	  }
}
