package com.nettom.ace.ucmdb.service.model.exception;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;

public class Port1NotFound extends UcmdbException {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3865855523582103179L;

	public Port1NotFound() {
		// TODO Auto-generated constructor stub
	}

	public Port1NotFound(String message, Throwable cause) {
		super(message, cause);
		// TODO Auto-generated constructor stub
	}

	public Port1NotFound(String message) {
		super(message);
		// TODO Auto-generated constructor stub
	}

	public Port1NotFound(String message, NeTypes type, Category cat) {
		super(message, type, cat);
		// TODO Auto-generated constructor stub
	}

	public Port1NotFound(String message, NeTypes type, Category cat, String errorType) {
		super(message, type, cat, errorType);
		// TODO Auto-generated constructor stub
	}

	public Port1NotFound(String message, NeTypes type, Category cat, Throwable cause) {
		super(message, type, cat, cause);
		// TODO Auto-generated constructor stub
	}

	public Port1NotFound(Throwable cause) {
		super(cause);
		// TODO Auto-generated constructor stub
	}

}
