package com.nettom.ace.ucmdb.domain.model.hibernate;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.FollowedVersioned;

/**
 * Devtrx entity. @author radhami
 */
@Entity
@Table(name = "DEVTRX")
public class Devtrx extends FollowedVersioned implements java.io.Serializable  {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String channel;
	private ChType chtype;
	private String bsMw;
	private BigDecimal chsequence;
	private String polarisation;
	
	public enum ChType {
		
		Up(2), Low(1), Unknown(-1);
		
		@SuppressWarnings("unused")
		private int value;
		
		ChType(int value) {
			this.value = value;
		}
		
		public static ChType getChType(String value) {
			
			if(ChType.Up.toString().equalsIgnoreCase(value))
				return Up;
			else if(ChType.Low.toString().equalsIgnoreCase(value))
				return Low;
			else if("H".equalsIgnoreCase(value))
				return Up;
			
			return Unknown;
		}

		public static ChType getOppositeChType(String value) 
		{
			if(ChType.Up.toString().equalsIgnoreCase(value))
				return Low;
			else if(ChType.Low.toString().equalsIgnoreCase(value))
				return Up;
			else if("H".equalsIgnoreCase(value))
				return Low;
			return Unknown;
		}
		
		public String toString() {
			
			switch (this)
			{
				case Up:
					return "U";
				case Low:
					return "L";
				case Unknown:
					return "Unknown";
				default:
					return "Unknown";
			}
		}
	}

	/** default constructor */
	public Devtrx() {
	}
	
	@Id
	@Column(name = "TRXIDX", unique = true, nullable = false, length = 32)
	public String getTrxidx() {
		return this.id;
	}

	public void setTrxidx(String trxidx) {
		this.id = trxidx;
	}
	
	
	
	@Column(name = "CHANNELIDX")
	public String getChannel() {
		return this.channel;
	}

	public void setChannel(String channel) {
		this.channel = channel;
	}
	
	@Column(name = "CHTYPE", length = 24)
	public ChType getChtype() {
		return this.chtype;
	}

	public void setChtype(ChType chtype) {
		this.chtype = chtype;
	}
	
	
	@Column(name = "CFGIDX", nullable = false)
	public String getBsMw() {
		return this.bsMw;
	}

	public void setBsMw(String bsMw) {
		this.bsMw = bsMw;
	}
	
	@Column(name = "CHSEQUENCE", nullable = false, precision = 22, scale = 0)
	public BigDecimal getChsequence() {
		return this.chsequence;
	}

	public void setChsequence(BigDecimal chsequence) {
		this.chsequence = chsequence;
	}
	
	@Column(name = "POLARISATION", length = 1)
	public String getPolarisation() {
		return this.polarisation;
	}

	public void setPolarisation(String polarisation) {
		this.polarisation = polarisation;
	}

}
