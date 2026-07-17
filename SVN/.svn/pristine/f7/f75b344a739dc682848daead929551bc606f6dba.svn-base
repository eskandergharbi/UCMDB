package com.nettom.ace.ucmdb.domain.model.hibernate;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.UniqueConstraint;

import com.nettom.ace.ucmdb.domain.model.FollowedVersioned;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.DateAttribute;

/**
 * Feeder entity. @author radhami
 */
@Entity
@Table(name = "FEEDERTYPE", uniqueConstraints = @UniqueConstraint(columnNames = { "DEVTYPE", "DEVNAME", "VERSION",
		"OWNER", "DATASET" }))
public class Feeder extends FollowedVersioned implements java.io.Serializable {

	// Fields

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
//	private String devidx;
//	private Date changedate;
//	private String changedby;
	private String chplanidx;
	private String comment1;
	private Date d1;
	private Date d2;
	private Date d3;
	private Date d4;
	private Date d5;
//	private String dataset;
	private String devname;
	private String devtype;
	private String feederloss;
	private BigDecimal frequband;
//	private Date insertdate;
	private String manufacturer;
//	private String owner;
	private String parentdevidx;
	private String s1;
	private String s2;
	private String s3;
	private String s4;
	private String s5;
	private String subtype;
//	private String version;
//	private Set<BsFeederMw> bsFeederMws = new HashSet<BsFeederMw>(0);
	private String catalog;

	// Constructors

	/** default constructor */
	public Feeder() {
	}

	/** minimal constructor */
	public Feeder(String devidx, LocalDateTime changedate, String devname, LocalDateTime insertdate, String owner,
			String version) {
		this.id = devidx;
		this.changedate = changedate;
		this.devname = devname;
		this.insertdate = insertdate;
		this.owner = owner;
		this.version = version;
	}

	/** full constructor */
	public Feeder(String devidx, LocalDateTime changedate, String changedby, String chplanidx, String comment1,
			Date d1, Date d2, Date d3, Date d4, Date d5, String dataset,
			String devname, String devtype, String feederloss, BigDecimal frequband, LocalDateTime insertdate,
			String manufacturer, String owner, String parentdevidx, String s1, String s2, String s3, String s4,
			String s5, String subtype, String version
//			,Set<BsFeederMw> bsFeederMws
	) {
		this.id = devidx;
		this.changedate = changedate;
		this.changedby = changedby;
		this.chplanidx = chplanidx;
		this.comment1 = comment1;
		this.d1 = d1;
		this.d2 = d2;
		this.d3 = d3;
		this.d4 = d4;
		this.d5 = d5;
		this.dataset = dataset;
		this.devname = devname;
		this.devtype = devtype;
		this.feederloss = feederloss;
		this.frequband = frequband;
		this.insertdate = insertdate;
		this.manufacturer = manufacturer;
		this.owner = owner;
		this.parentdevidx = parentdevidx;
		this.s1 = s1;
		this.s2 = s2;
		this.s3 = s3;
		this.s4 = s4;
		this.s5 = s5;
		this.subtype = subtype;
		this.version = version;
//		this.bsFeederMws = bsFeederMws;
	}

	// Property accessors
	@Id
	@Column(name = "DEVIDX", unique = true, nullable = false, length = 32)
	public String getDevidx() {
		return this.id;
	}

	public void setDevidx(String devidx) {
		this.id = devidx;
	}

	@Column(name = "CHPLANIDX", length = 32)
	public String getChplanidx() {
		return this.chplanidx;
	}

	public void setChplanidx(String chplanidx) {
		this.chplanidx = chplanidx;
	}

	@Column(name = "COMMENT1")
	public String getComment1() {
		return this.comment1;
	}

	public void setComment1(String comment1) {
		this.comment1 = comment1;
	}

	@Temporal(TemporalType.DATE)
	@Column(name = "D1", length = 7)
	public Date getD1() {
		return this.d1;
	}

	public void setD1(Date d1) {
		this.d1 = d1;
	}

	@Temporal(TemporalType.DATE)
	@Column(name = "D2", length = 7)
	public Date getD2() {
		return this.d2;
	}

	public void setD2(Date d2) {
		this.d2 = d2;
	}

	@Temporal(TemporalType.DATE)
	@Column(name = "D3", length = 7)
	public Date getD3() {
		return this.d3;
	}

	public void setD3(Date d3) {
		this.d3 = d3;
	}

	@Temporal(TemporalType.DATE)
	@Column(name = "D4", length = 7)
	public Date getD4() {
		return this.d4;
	}

	public void setD4(Date d4) {
		this.d4 = d4;
	}

	@Temporal(TemporalType.DATE)
	@Column(name = "D5", length = 7)
	public Date getD5() {
		return this.d5;
	}

	public void setD5(Date d5) {
		this.d5 = d5;
	}

	@Column(name = "DATASET", length = 8)
	public String getDataset() {
		return this.dataset;
	}

	public void setDataset(String dataset) {
		this.dataset = dataset;
	}

	@Column(name = "DEVNAME", nullable = false, length = 40)
	public String getDevname() {
		return this.devname;
	}

	public void setDevname(String devname) {
		this.devname = devname;
	}

	@Column(name = "DEVTYPE", length = 16)
	public String getDevtype() {
		return this.devtype;
	}

	public void setDevtype(String devtype) {
		this.devtype = devtype;
	}

	@Column(name = "FEEDERLOSS", length = 24)
	public String getFeederloss() {
		return this.feederloss;
	}

	public void setFeederloss(String feederloss) {
		this.feederloss = feederloss;
	}

	@Column(name = "FREQUBAND", length = 24)
	public BigDecimal getFrequband() {
		return this.frequband;
	}

	public void setFrequband(BigDecimal frequband) {
		this.frequband = frequband;
	}

	@Column(name = "MANUFACTURER", length = 40)
	public String getManufacturer() {
		return this.manufacturer;
	}

	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}

	@Column(name = "OWNER", nullable = false, length = 16)
	public String getOwner() {
		return this.owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	@Column(name = "PARENTDEVIDX", length = 32)
	public String getParentdevidx() {
		return this.parentdevidx;
	}

	public void setParentdevidx(String parentdevidx) {
		this.parentdevidx = parentdevidx;
	}

	@Column(name = "S1", length = 24)
	public String getS1() {
		return this.s1;
	}

	public void setS1(String s1) {
		this.s1 = s1;
	}

	@Column(name = "S2", length = 24)
	public String getS2() {
		return this.s2;
	}

	public void setS2(String s2) {
		this.s2 = s2;
	}

	@Column(name = "S3", length = 24)
	public String getS3() {
		return this.s3;
	}

	public void setS3(String s3) {
		this.s3 = s3;
	}

	@Column(name = "S4", length = 24)
	public String getS4() {
		return this.s4;
	}

	public void setS4(String s4) {
		this.s4 = s4;
	}

	@Column(name = "S5", length = 24)
	public String getS5() {
		return this.s5;
	}

	public void setS5(String s5) {
		this.s5 = s5;
	}

	@Column(name = "SUBTYPE", length = 16)
	public String getSubtype() {
		return this.subtype;
	}

	public void setSubtype(String subtype) {
		this.subtype = subtype;
	}

	@Column(name = "VERSION", nullable = false, length = 16)
	public String getVersion() {
		return this.version;
	}

	public void setVersion(String version) {
		this.version = version;
	}

//	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "feeder")
//	public Set<BsFeederMw> getBsFeederMws() {
//		return this.bsFeederMws;
//	}
//
//	public void setBsFeederMws(Set<BsFeederMw> bsFeederMws) {
//		this.bsFeederMws = bsFeederMws;
//	}
	public void setCatalog(String catalog) {
		this.catalog = catalog;
	}

	@Column(name = "CATALOGID", nullable = false)
	public String getCatalog() {
		return catalog;
	}

}