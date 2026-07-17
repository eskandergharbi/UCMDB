package com.nettom.ace.ucmdb.ui.explorer;

public class UcmdbExporterException extends RuntimeException{
	
	UcmdbExporterException(String message) {
		super(message);
	}
	
	UcmdbExporterException(String message, Exception e) {
		super(message, e);
	}

}
