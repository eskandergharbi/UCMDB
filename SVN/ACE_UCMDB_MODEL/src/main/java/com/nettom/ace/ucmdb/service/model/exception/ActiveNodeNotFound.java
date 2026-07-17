package com.nettom.ace.ucmdb.service.model.exception;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;

public class ActiveNodeNotFound extends UcmdbException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 445520187971347563L;

	public ActiveNodeNotFound() {
		// TODO Auto-generated constructor stub
	}

	public ActiveNodeNotFound(String message, Throwable cause) {
		super(message, cause);
		// TODO Auto-generated constructor stub
	}

	public ActiveNodeNotFound(String message) {
		super(message);
		// TODO Auto-generated constructor stub
	}

	public ActiveNodeNotFound(String message, NeTypes type, Category cat) {
		super(message, type, cat);
		// TODO Auto-generated constructor stub
	}

	public ActiveNodeNotFound(String message, NeTypes type, Category cat, String errorType) {
		super(message, type, cat, errorType);
		// TODO Auto-generated constructor stub
	}

	public ActiveNodeNotFound(String message, NeTypes type, Category cat, Throwable cause) {
		super(message, type, cat, cause);
		// TODO Auto-generated constructor stub
	}

	public ActiveNodeNotFound(Throwable cause) {
		super(cause);
		// TODO Auto-generated constructor stub
	}

}
