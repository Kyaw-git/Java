package com.jdc.balance.core.payload.input;




public interface TransactionInputBase {
	
	TransactonType type();
	bigdecimal amount();
	localdate date();
	String description();
	
	

}
