package com.nettom.ace.ucmdb.domain.exception;

import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;

public class ValidationException extends RuntimeException{

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private NeTypes nepType = null;
	private Category cat = null;
	private String errorType = "Error";
	
	public ValidationException() {
		super();
	}
	
	public ValidationException(String message, Throwable cause) {
		super(message, cause);
	}
	
	public ValidationException(String message) {
		super(message);
	}
	
	public ValidationException(String message, NeTypes type, Category cat) {
		super(message);
		this.nepType = type;
		this.cat = cat;
	}
	
	public ValidationException(String message, NeTypes type, Category cat,String errorType) {
		super(message);
		this.nepType = type;
		this.cat = cat;
		this.errorType = errorType;
	}
	
	public ValidationException(String message, NeTypes type, Category cat, Throwable cause) {
		super(message, cause);
		this.nepType = type;
		this.cat = cat;
	}
	
	public ValidationException(Throwable cause) {
		super(cause);
	}
	
	public Category getCat() {
		return cat;
	}
	
	public void setCat(Category cat) {
		this.cat = cat;
	}
	
	public String getErrorType() {
		return errorType;
	}
	
	public void setErrorType(String errorType) {
		this.errorType = errorType;
	}
	
	public NeTypes getNepType() {
		return nepType;
	}
	
	public void setNepType(NeTypes nepType) {
		this.nepType = nepType;
	}
	

}
