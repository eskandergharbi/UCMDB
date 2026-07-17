package com.nettom.ace.ucmdb.domain.service.common;	

/**
* 
*/
 
/**
* Copyright (C) MobiNetS SAL
* All Rights Reserved.
*
* @author ajouz
*/
 
public class DefaultCsvHandler implements ICsvHandler {
 
	/**
	 * 
	 */
	public DefaultCsvHandler() {
		super();
	}
 
	/* (non-Javadoc)
	 * @see com.mobinets.commons.csv.ICsvHandler#startDocument()
	 */
	public void startDocument() {
	}
 
	/* (non-Javadoc)
	 * @see com.mobinets.commons.csv.ICsvHandler#line(java.lang.String[], int)
	 */
	public void line(String[] _cols, int _lineNumber) {
	}
 
	/* (non-Javadoc)
	 * @see com.mobinets.commons.csv.ICsvHandler#endDocument()
	 */
	public void endDocument() {
	}
 
	/* (non-Javadoc)
	 * @see com.mobinets.commons.csv.ICsvHandler#error(java.lang.Exception)
	 */
	public void error(Exception _e) {
	}
 
}