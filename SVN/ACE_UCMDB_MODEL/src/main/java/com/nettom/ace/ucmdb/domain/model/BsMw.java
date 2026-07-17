package com.nettom.ace.ucmdb.domain.model;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.hibernate.Devtrx;

/**
 * BsMw entity. @author radhami
 */
@Entity
@Table(name = "BS_MW")
public class BsMw extends FollowedVersioned implements java.io.Serializable {

	// Fields

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	// private String cfgidx;
	private String location;
	private String chanplan;
	private String equipment;
	// private String altitude;
	private String antheight;
	private String cellname;
	private String cfglevel;
	private String cfgtype;
	// private Date changedate;
	// private String changedby;
	private String comment1;
	private Date d1;
	private Date d2;
	private Date d3;
	private Date d4;
	private Date d5;
	// private String dataset;
	private String degradation;
	// private Date insertdate;
	// private Double latitude;
	// private Double longitude;
	// private String owner;
	private String parentcfgidx;
	private String parentcfgidx2;
	private String planner;
	private String plotstring;
	private String power;
	private String powerrange;
	private String rxbranchingloss;
	private String rxloss;
	private String s1;
	private String mcsobject;
	// private String s10;
	private String s2;
	private String s3;
	private String s4;
	private String s5;
	private String s6;
	private String s7;
	private String s8;
	private String s9;
	private String txbranchingloss;
	private String txloss;
	private String pathMwForNodeidx1;
	// private Antennacfg antennacfg;
	// private Set<LegMw> legMwsForNodeidx1 = new HashSet<LegMw>(0);
	// private Set<Devtrx> devtrxes = new HashSet<Devtrx>(0);
	// private Set<ReflectorCfgMw> reflectorCfgMws = new HashSet<ReflectorCfgMw>(0);
	// private Set<PathMw> pathMwsForNodeidx2 = new HashSet<PathMw>(0);
	private String legMwForNodeidx1;
	// private BsFeederMw bsFeederMw;
	private String reflectorCfgMw;
	private String pathMwForNodeidx2;
	// private LegMw legMwsForNodeidx2;

	//private String antennacfg1;
	private String antennacfg2;

	private String bsFeederMw1;
	private String bsFeederMw2;
	private String bsFeederMw3;
	private String bsFeederMw4;// used for diversity

	private String devtrx1;
	private String devtrx2;

	private String tranavObjective;
	private String atpcpower;
	private Double circulatorBranchingLoss;
	private Antennacfg antennacfg1;
	private Set<Antennacfg> antennacfgs = new HashSet<Antennacfg>(0);
	private Set<Devtrx> devtrxes = new HashSet<Devtrx>();
	// private Idu idu;

	// Constructors

	/** default constructor */
	public BsMw() {
	}

	/** minimal constructor */
	public BsMw(String cfgidx, String location, String cellname, String cfglevel, String cfgtype,
			LocalDateTime changedate, String dataset, LocalDateTime insertdate, String owner, String version) {
		// this.cfgidx = cfgidx;
		super(cfgidx, changedate, null, dataset, insertdate, owner, version);
		this.location = location;
		this.cellname = cellname;
		this.cfglevel = cfglevel;
		this.cfgtype = cfgtype;
		// this.changedate = changedate;
		// this.dataset = dataset;
		// this.insertdate = insertdate;
		this.owner = owner;
		this.version = version;
	}

	/** full constructor */
	public BsMw(String cfgidx, String location, String chanplan, String equipment, String antheight, String cellname,
			String cfglevel, String cfgtype, LocalDateTime changedate, String changedby, String comment1, Date d1,
			Date d2, Date d3, Date d4, Date d5, String dataset, String degradation, LocalDateTime insertdate,
			String owner, String parentcfgidx, String parentcfgidx2, String planner, String plotstring, String power,
			String powerrange, String rxbranchingloss, String rxloss, String s1, String mcsobject, String s2, String s3,
			String s4, String s5, String s6, String s7, String s8, String s9, String txbranchingloss, String txloss,
			String version, String pathMwForNodeidx1,

			String legMwForNodeidx1, String reflectorCfgMw, String pathMwForNodeidx2, String tRAnAvObjective,
			String atpcPower) {
		// this.cfgidx = cfgidx;
		super(cfgidx, changedate, changedby, dataset, insertdate, owner, version);
		this.location = location;
		this.chanplan = chanplan;
		this.equipment = equipment;
		// this.altitude = altitude;
		this.antheight = antheight;
		this.cellname = cellname;
		this.cfglevel = cfglevel;
		this.cfgtype = cfgtype;
		// this.changedate = changedate;
		// this.changedby = changedby;
		this.comment1 = comment1;
		this.d1 = d1;
		this.d2 = d2;
		this.d3 = d3;
		this.d4 = d4;
		this.d5 = d5;
		// this.dataset = dataset;
		this.degradation = degradation;
		// this.insertdate = insertdate;
		// this.latitude = latitude;
		// this.longitude = longitude;
		// this.owner = owner;
		this.parentcfgidx = parentcfgidx;
		this.parentcfgidx2 = parentcfgidx2;
		this.planner = planner;
		this.plotstring = plotstring;
		this.power = power;
		this.powerrange = powerrange;
		this.rxbranchingloss = rxbranchingloss;
		this.rxloss = rxloss;
		this.s1 = s1;
		this.mcsobject = mcsobject;
		// this.s10 = s10;
		this.s2 = s2;
		this.s3 = s3;
		this.s4 = s4;
		this.s5 = s5;
		this.s6 = s6;
		this.s7 = s7;
		this.s8 = s8;
		this.s9 = s9;
		this.txbranchingloss = txbranchingloss;
		this.txloss = txloss;
		// this.version = version;
		this.pathMwForNodeidx1 = pathMwForNodeidx1;
		this.legMwForNodeidx1 = legMwForNodeidx1;
		this.reflectorCfgMw = reflectorCfgMw;
		this.pathMwForNodeidx2 = pathMwForNodeidx2;
		this.tranavObjective = tRAnAvObjective;
		this.atpcpower = atpcPower;
	}

	// Property accessors
	@Id
	@Column(name = "CFGIDX", unique = true, nullable = false, length = 32)
	public String getCfgidx() {
		return this.id;
	}

	public void setCfgidx(String cfgidx) {
		this.id = cfgidx;
	}

	@Column(name = "LOCIDX", nullable = false)
	public String getLocation() {
		return this.location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	@Column(name = "CHPLANIDX")
	public String getChanplan() {
		return this.chanplan;
	}

	public void setChanplan(String chanplan) {
		this.chanplan = chanplan;
	}

	@Column(name = "DEVIDX")
	public String getEquipment() {
		return this.equipment;
	}

	public void setEquipment(String equipment) {
		this.equipment = equipment;
	}

	// @Column(name = "ALTITUDE", length = 24)
	// public String getAltitude() {
	// return this.altitude;
	// }
	//
	// public void setAltitude(String altitude) {
	// this.altitude = altitude;
	// }

	@Column(name = "ANTHEIGHT", length = 24)
	public String getAntheight() {
		return this.antheight;
	}

	public void setAntheight(String antheight) {
		this.antheight = antheight;
	}

	@Column(name = "CELLNAME", nullable = false, length = 21)
	public String getCellname() {
		return this.cellname;
	}

	public void setCellname(String cellname) {
		this.cellname = cellname;
	}

	@Column(name = "CFGLEVEL", nullable = false, length = 1)
	public String getCfglevel() {
		return this.cfglevel;
	}

	public void setCfglevel(String cfglevel) {
		this.cfglevel = cfglevel;
	}

	@Column(name = "CFGTYPE", nullable = false, length = 16)
	public String getCfgtype() {
		return this.cfgtype;
	}

	public void setCfgtype(String cfgtype) {
		this.cfgtype = cfgtype;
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

	@Override
	@Column(name = "DATASET", nullable = false, length = 8)
	public String getDataset() {
		return this.dataset;
	}

	@Override
	public void setDataset(String dataset) {
		this.dataset = dataset;
	}

	@Column(name = "DEGRADATION", length = 24)
	public String getDegradation() {
		return this.degradation;
	}

	public void setDegradation(String degradation) {
		this.degradation = degradation;
	}

	// @Column(name = "LATITUDE", precision = 126, scale = 0)
	// public Double getLatitude() {
	// return this.latitude;
	// }
	//
	// public void setLatitude(Double latitude) {
	// this.latitude = latitude;
	// }
	//
	// @Column(name = "LONGITUDE", precision = 126, scale = 0)
	// public Double getLongitude() {
	// return this.longitude;
	// }
	//
	// public void setLongitude(Double longitude) {
	// this.longitude = longitude;
	// }

	@Override
	@Column(name = "OWNER", nullable = false, length = 16)
	public String getOwner() {
		return this.owner;
	}

	@Override
	public void setOwner(String owner) {
		this.owner = owner;
	}

	@Column(name = "PARENTCFGIDX", length = 32)
	public String getParentcfgidx() {
		return this.parentcfgidx;
	}

	public void setParentcfgidx(String parentcfgidx) {
		this.parentcfgidx = parentcfgidx;
	}

	@Column(name = "PARENTCFGIDX2", length = 32)
	public String getParentcfgidx2() {
		return this.parentcfgidx2;
	}

	public void setParentcfgidx2(String parentcfgidx2) {
		this.parentcfgidx2 = parentcfgidx2;
	}

	@Column(name = "PLANNER", length = 16)
	public String getPlanner() {
		return this.planner;
	}

	public void setPlanner(String planner) {
		this.planner = planner;
	}

	@Column(name = "PLOTSTRING", length = 8)
	public String getPlotstring() {
		return this.plotstring;
	}

	public void setPlotstring(String plotstring) {
		this.plotstring = plotstring;
	}

	@Column(name = "POWER", length = 24)
	public String getPower() {
		return this.power;
	}

	public void setPower(String power) {
		this.power = power;
	}

	@Column(name = "POWERRANGE", length = 24)
	public String getPowerrange() {
		return this.powerrange;
	}

	public void setPowerrange(String powerrange) {
		this.powerrange = powerrange;
	}

	@Column(name = "RXBRANCHINGLOSS", length = 24)
	public String getRxbranchingloss() {
		return this.rxbranchingloss;
	}

	public void setRxbranchingloss(String rxbranchingloss) {
		this.rxbranchingloss = rxbranchingloss;
	}

	@Column(name = "RXLOSS", length = 24)
	public String getRxloss() {
		return this.rxloss;
	}

	public void setRxloss(String rxloss) {
		this.rxloss = rxloss;
	}

	@Column(name = "S1", length = 24)
	public String getS1() {
		return this.s1;
	}

	public void setS1(String s1) {
		this.s1 = s1;
	}

	@Column(name = "S10", nullable = true)
	public String getMcsobject() {
		return this.mcsobject;
	}

	public void setMcsobject(String mcsobject) {
		this.mcsobject = mcsobject;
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

	@Column(name = "S4")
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

	@Column(name = "S6", length = 24)
	public String getS6() {
		return this.s6;
	}

	public void setS6(String s6) {
		this.s6 = s6;
	}

	@Column(name = "S7", length = 24)
	public String getS7() {
		return this.s7;
	}

	public void setS7(String s7) {
		this.s7 = s7;
	}

	@Column(name = "S8", length = 24)
	public String getS8() {
		return this.s8;
	}

	public void setS8(String s8) {
		this.s8 = s8;
	}

	@Column(name = "S9", length = 24)
	public String getS9() {
		return this.s9;
	}

	public void setS9(String s9) {
		this.s9 = s9;
	}

	@Column(name = "TXBRANCHINGLOSS", length = 24)
	public String getTxbranchingloss() {
		return this.txbranchingloss;
	}

	public void setTxbranchingloss(String txbranchingloss) {
		this.txbranchingloss = txbranchingloss;
	}

	@Column(name = "TXLOSS", length = 24)
	public String getTxloss() {
		return this.txloss;
	}

	public void setTxloss(String txloss) {
		this.txloss = txloss;
	}

	@Override
	@Column(name = "VERSION", nullable = false, length = 16)
	public String getVersion() {
		return this.version;
	}

	@Override
	public void setVersion(String version) {
		this.version = version;
	}

	public void setReflectorCfgMw(String reflectorCfgMw) {
		this.reflectorCfgMw = reflectorCfgMw;
	}

	@Column(name = "TRANAVOBJECTIVE", length = 24)
	public String getTRAnAvObjective() {
		return this.tranavObjective;
	}

	public void setTRAnAvObjective(String tRAnAvObjective) {
		this.tranavObjective = tRAnAvObjective;
	}

	@Column(name = "ATPCPOWER", length = 200)
	public String getAtpcPower() {
		return this.atpcpower;
	}

	public void setAtpcPower(String atpcPower) {
		this.atpcpower = atpcPower;
	}
	
}