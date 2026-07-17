package com.nettom.ace.ucmdb.domain.exception;

import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;

public class UcmdbException extends Exception {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private NeTypes nepType = null;
	private Category cat = null;
	private String errorType = "Error";
	
	public UcmdbException() {
		super();
	}
	
	public UcmdbException(String message, Throwable cause) {
		super(message, cause);
	}
	
	public UcmdbException(String message) {
		super(message);
	}
	
	public UcmdbException(String message, NeTypes type, Category cat) {
		super(message);
		this.nepType = type;
		this.cat = cat;
	}
	
	public UcmdbException(String message, NeTypes type, Category cat,String errorType) {
		super(message);
		this.nepType = type;
		this.cat = cat;
		this.errorType = errorType;
	}
	
	public UcmdbException(String message, NeTypes type, Category cat, Throwable cause) {
		super(message, cause);
		this.nepType = type;
		this.cat = cat;
	}
	
	public UcmdbException(Throwable cause) {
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
