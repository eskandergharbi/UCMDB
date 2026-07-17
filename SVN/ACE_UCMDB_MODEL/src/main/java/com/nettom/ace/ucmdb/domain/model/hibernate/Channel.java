package com.nettom.ace.ucmdb.domain.model.hibernate;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import com.nettom.ace.ucmdb.domain.model.NepObject;

/**
 * Channel entity. @author radhami
 */
@SuppressWarnings("rawtypes")
@Entity
@Table(name = "CHANNEL", uniqueConstraints = @UniqueConstraint(columnNames = {
		"CHPLANIDX", "UPFREQ", "DOWNFREQ" }))
public class Channel extends NepObject implements java.io.Serializable, Comparable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String chanplan;
	private BigDecimal upfreq;
	private BigDecimal downfreq;
	private String name;

	@Id
	@Column(name = "CHANNEL_IDX", unique = true, nullable = false, length = 32)
	public String getId() {
		return this.id;
	}

	public void setId(String channelIdx) {
		this.id = channelIdx;
	}
	
	@Override
	public int compareTo(Object o) {
		// TODO Auto-generated method stub
		return 0;
	}
	
	@Column(name = "CHPLANIDX", nullable = false)
	public String getChanplan() {
		return this.chanplan;
	}

	public void setChanplan(String chanplan) {
		this.chanplan = chanplan;
	}
	
	@Column(name = "UPFREQ", nullable = false, precision = 22, scale = 0)
	public BigDecimal getUpfreq() {
		return this.upfreq;
	}

	public void setUpfreq(BigDecimal upfreq) {
		this.upfreq = upfreq;
	}
	
	@Column(name = "DOWNFREQ", nullable = false, precision = 22, scale = 0)
	public BigDecimal getDownfreq() {
		return this.downfreq;
	}

	public void setDownfreq(BigDecimal downfreq) {
		this.downfreq = downfreq;
	}
	
	@Column(name = "NAME", nullable = false, length = 16)
	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}


}
