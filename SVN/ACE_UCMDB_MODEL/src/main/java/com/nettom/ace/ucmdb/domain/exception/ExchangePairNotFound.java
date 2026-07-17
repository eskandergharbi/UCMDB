package com.nettom.ace.ucmdb.domain.exception;

import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;

public class ExchangePairNotFound  extends UcmdbException{

	/**
	 * 
	 */
	private static final long serialVersionUID = 4737293106544218359L;

	public ExchangePairNotFound() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ExchangePairNotFound(String message, NeTypes type, Category cat, String errorType) {
		super(message, type, cat, errorType);
		// TODO Auto-generated constructor stub
	}

	public ExchangePairNotFound(String message, NeTypes type, Category cat, Throwable cause) {
		super(message, type, cat, cause);
		// TODO Auto-generated constructor stub
	}

	public ExchangePairNotFound(String message, NeTypes type, Category cat) {
		super(message, type, cat);
		// TODO Auto-generated constructor stub
	}

	public ExchangePairNotFound(String message, Throwable cause) {
		super(message, cause);
		// TODO Auto-generated constructor stub
	}

	public ExchangePairNotFound(String message) {
		super(message);
		// TODO Auto-generated constructor stub
	}

	public ExchangePairNotFound(Throwable cause) {
		super(cause);
		// TODO Auto-generated constructor stub
	}

	

}
