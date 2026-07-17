package com.nettom.ace.ucmdb.domain.dto;


import java.io.Serializable;

public class CutoverInput implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 7541371999927988414L;
	private String subscriberNumber;
	private String device_name_v;
	private String device_name_d;
	private String mdfh_code;
	private String mdfh_code2;
	private Integer mdfh_port_column;
	private Integer mdfh_port_row;
	private String mdfh_port_name;
	private String tid;
	private String  error;
	private Integer errorCounter = 0;
	
	
	public CutoverInput() {
		
	}


	public String getSubscriberNumber() {
		return subscriberNumber;
	}


	public void setSubscriberNumber(String subscriberNumber) {
		this.subscriberNumber = subscriberNumber;
	}

	public String getDevice_name_v() {
		return device_name_v;
	}

	public void setDevice_name_v(String device_name_v) {
		this.device_name_v = device_name_v;
	}


	public String getDevice_name_d() {
		return device_name_d;
	}


	public void setDevice_name_d(String device_name_d) {
		this.device_name_d = device_name_d;
	}


	public String getTid() {
		return tid;
	}


	public void setTid(String tid) {
		this.tid = tid;
	}
	
	public String getError() {
		return error;
	}
	
	public String getMdfh_code() {
		return mdfh_code;
	}

	public void setMdfh_code(String mdfh_code) {
		this.mdfh_code = mdfh_code;
	}

	public Integer getMdfh_port_column() {
		return mdfh_port_column;
	}

	public void setMdfh_port_column(Integer mdfh_port_column) {
		this.mdfh_port_column = mdfh_port_column;
	}

	public Integer getMdfh_port_row() {
		return mdfh_port_row;
	}

	public void setMdfh_port_row(Integer mdfh_port_row) {
		this.mdfh_port_row = mdfh_port_row;
	}
		
	public String getMdfh_port_name() {
		return mdfh_port_name;
	}

	public void setMdfh_port_name(String mdfh_port_name) {
		this.mdfh_port_name = mdfh_port_name;
	}
	
	public String getMdfh_code2() {
		return mdfh_code2;
	}

	public void setMdfh_code2(String mdfh_code2) {
		this.mdfh_code2 = mdfh_code2;
	}

	public void setError(String error, boolean increment) {
		if (increment) {
			if (error != null && !error.isEmpty()) {
				errorCounter++;
				String newError;
				if (this.error != null)
					newError = this.error + " <" + errorCounter + "> " + error;
				else
					newError = " <" + errorCounter + "> " + error;
				this.error = newError;
			}
		} else {
			errorCounter = 1;
			this.error = error;
		}
	}

}