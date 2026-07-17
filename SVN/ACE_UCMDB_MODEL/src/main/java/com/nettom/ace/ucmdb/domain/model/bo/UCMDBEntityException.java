package com.nettom.ace.ucmdb.domain.model.bo;

import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;

public class UCMDBEntityException extends Exception {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Category cat;

	/**
	 * Default Constructor
	 */
	public UCMDBEntityException() {
		super();
	}

	/**
	 * Constructor
	 * 
	 * @param message
	 */
	public UCMDBEntityException(String message) {
		super(message);
	}

	/**
	 * Constructor
	 * 
	 * @param message
	 * @param cause
	 */
	public UCMDBEntityException(String message, Throwable cause) {
		super(message, cause);
	}

	/**
	 * Constructor
	 * 
	 * @param cause
	 */
	public UCMDBEntityException(Throwable cause) {
		super(cause);
	}

	public Category getCat() {
		return cat;
	}

	public void setCat(Category cat) {
		this.cat = cat;
	}
}
