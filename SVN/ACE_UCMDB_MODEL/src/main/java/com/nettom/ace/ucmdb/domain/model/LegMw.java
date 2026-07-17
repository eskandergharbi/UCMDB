package com.nettom.ace.ucmdb.domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.persistence.UniqueConstraint;

import com.nettom.ace.ucmdb.domain.model.PathMw.PathMWConfiguration;



/**
 * LegMw entity. @author radhami
 */
@Entity
@Table(name = "LEG_MW", uniqueConstraints = @UniqueConstraint(columnNames = {
		"PORTIDX1", "PORTIDX2", "NODEIDX1", "NODEIDX2", "VERSION", "OWNER",
		"DATASET", "PATHIDX" }))
public class LegMw extends FollowedVersioned implements java.io.Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	// Fields

	//	private String pathidx;
	private String bsMwByNodeidx1;
	private String pathMw;
	private String bsMwByNodeidx2;
	private String addloss;
	private String branching;
	private String callsign;
	private BigDecimal capacity12;
	private BigDecimal capacity21;
	//	private Date changedate;
	//	private String changedby;
	private BigDecimal channels;
	private String comment1;
	private PathMWConfiguration configuration;
	private String contactname;
	private String contacttel;
	//	private String dataset;
	private BigDecimal dfm;
	private String direction;
	private BigDecimal distance2d;
	private BigDecimal distance3d;
	private String elementid;
	private String elementtype;
	//	private Date insertdate;
	private String licensee;
	private String operator;
	//	private String owner;
	private String pathname;
	private String pathowner;
	private String pathtype;
	private String pathtype2;
	private String planner;
	private String plotstring;
	private String portidx1;
	private String portidx2;
	private BigDecimal rainintensity;
	private String rbercontribution;
	private String s1;
	private String s10;
	private String s2;
	private String s3;
	private String s4;
	private String s5;
	private String s6;
	private String s7;
	private String s8;
	private String s9;
	private String terraintype;
	private BigDecimal traffic12;
	private BigDecimal traffic21;
	private String unavailabilitycontribution;
	//	private String version;

	// Constructors

	/** default constructor */
	public LegMw() {
	}

	/** minimal constructor */
	public LegMw(String pathidx, String bsMwByNodeidx1, String bsMwByNodeidx2,
			LocalDateTime changedate, String dataset, LocalDateTime insertdate, String owner,
			String pathname, String pathtype, String version) {
		this.id = pathidx;
		this.bsMwByNodeidx1 = bsMwByNodeidx1;
		this.bsMwByNodeidx2 = bsMwByNodeidx2;
		this.changedate = changedate;
		this.dataset = dataset;
		this.insertdate = insertdate;
		this.owner = owner;
		this.pathname = pathname;
		this.pathtype = pathtype;
		this.version = version;
	}

	/** full constructor */
	public LegMw(String pathidx, String bsMwByNodeidx1, String pathMw,
			String bsMwByNodeidx2, String addloss, String branching,
			String callsign, BigDecimal capacity12, BigDecimal capacity21,
			LocalDateTime changedate, String changedby, BigDecimal channels,
			String comment1, PathMWConfiguration configuration, String contactname,
			String contacttel, String dataset, BigDecimal dfm,
			String direction, BigDecimal distance2d, BigDecimal distance3d,
			String elementid, String elementtype, LocalDateTime insertdate,
			String licensee, String operator, String owner, String pathname,
			String pathowner, String pathtype, String pathtype2,
			String planner, String plotstring, String portidx1,
			String portidx2, BigDecimal rainintensity, String rbercontribution,
			String s1, String s10, String s2, String s3, String s4, String s5,
			String s6, String s7, String s8, String s9, String terraintype,
			BigDecimal traffic12, BigDecimal traffic21,
			String unavailabilitycontribution, String version) {
		this.id = pathidx;
		this.bsMwByNodeidx1 = bsMwByNodeidx1;
		this.pathMw = pathMw;
		this.bsMwByNodeidx2 = bsMwByNodeidx2;
		this.addloss = addloss;
		this.branching = branching;
		this.callsign = callsign;
		this.capacity12 = capacity12;
		this.capacity21 = capacity21;
		this.changedate = changedate;
		this.changedby = changedby;
		this.channels = channels;
		this.comment1 = comment1;
		this.configuration = configuration;
		this.contactname = contactname;
		this.contacttel = contacttel;
		this.dataset = dataset;
		this.dfm = dfm;
		this.direction = direction;
		this.distance2d = distance2d;
		this.distance3d = distance3d;
		this.elementid = elementid;
		this.elementtype = elementtype;
		this.insertdate = insertdate;
		this.licensee = licensee;
		this.operator = operator;
		this.owner = owner;
		this.pathname = pathname;
		this.pathowner = pathowner;
		this.pathtype = pathtype;
		this.pathtype2 = pathtype2;
		this.planner = planner;
		this.plotstring = plotstring;
		this.portidx1 = portidx1;
		this.portidx2 = portidx2;
		this.rainintensity = rainintensity;
		this.rbercontribution = rbercontribution;
		this.s1 = s1;
		this.s10 = s10;
		this.s2 = s2;
		this.s3 = s3;
		this.s4 = s4;
		this.s5 = s5;
		this.s6 = s6;
		this.s7 = s7;
		this.s8 = s8;
		this.s9 = s9;
		this.terraintype = terraintype;
		this.traffic12 = traffic12;
		this.traffic21 = traffic21;
		this.unavailabilitycontribution = unavailabilitycontribution;
		this.version = version;
	}

	// Property accessors
	@Id
	@Column(name = "PATHIDX", unique = true, nullable = false, length = 32)
	public String getPathidx() {
		return this.id;
	}

	public void setPathidx(String pathidx) {
		this.id = pathidx;
	}

	@Column(name = "NODEIDX1", nullable = false)
	public String getBsMwByNodeidx1() {
		return this.bsMwByNodeidx1;
	}

	public void setBsMwByNodeidx1(String bsMwByNodeidx1) {
		this.bsMwByNodeidx1 = bsMwByNodeidx1;
	}

	@Column(name = "PARENTPATHIDX")
	public String getPathMw() {
		return this.pathMw;
	}

	public void setPathMw(String pathMw) {
		this.pathMw = pathMw;
	}

	@Column(name = "NODEIDX2", nullable = false)
	public String getBsMwByNodeidx2() {
		return this.bsMwByNodeidx2;
	}

	public void setBsMwByNodeidx2(String bsMwByNodeidx2) {
		this.bsMwByNodeidx2 = bsMwByNodeidx2;
	}

	@Column(name = "ADDLOSS", length = 24)
	public String getAddloss() {
		return this.addloss;
	}

	public void setAddloss(String addloss) {
		this.addloss = addloss;
	}

	@Column(name = "BRANCHING", length = 24)
	public String getBranching() {
		return this.branching;
	}

	public void setBranching(String branching) {
		this.branching = branching;
	}

	@Column(name = "CALLSIGN", length = 20)
	public String getCallsign() {
		return this.callsign;
	}

	public void setCallsign(String callsign) {
		this.callsign = callsign;
	}

	@Column(name = "CAPACITY12", precision = 22, scale = 0)
	public BigDecimal getCapacity12() {
		return this.capacity12;
	}

	public void setCapacity12(BigDecimal capacity12) {
		this.capacity12 = capacity12;
	}

	@Column(name = "CAPACITY21", precision = 22, scale = 0)
	public BigDecimal getCapacity21() {
		return this.capacity21;
	}

	public void setCapacity21(BigDecimal capacity21) {
		this.capacity21 = capacity21;
	}

	@Column(name = "CHANNELS", precision = 22, scale = 0)
	public BigDecimal getChannels() {
		return this.channels;
	}

	public void setChannels(BigDecimal channels) {
		this.channels = channels;
	}

	@Column(name = "COMMENT1")
	public String getComment1() {
		return this.comment1;
	}

	public void setComment1(String comment1) {
		this.comment1 = comment1;
	}

	@Transient
	public PathMWConfiguration getConfigurationJ() {
		return this.configuration;
	}

	public void setConfigurationJ(PathMWConfiguration configuration) {
		this.configuration = configuration;
	}

	@Column(name = "CONFIGURATION", length = 24)
	public String getConfiguration() {
		return this.configuration.toString();
	}

	public void setConfiguration(String configuration) {
		this.configuration = PathMWConfiguration.getMWConfiguration(configuration);
	}

	@Column(name = "CONTACTNAME", length = 40)
	public String getContactname() {
		return this.contactname;
	}

	public void setContactname(String contactname) {
		this.contactname = contactname;
	}

	@Column(name = "CONTACTTEL", length = 40)
	public String getContacttel() {
		return this.contacttel;
	}

	public void setContacttel(String contacttel) {
		this.contacttel = contacttel;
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

	@Column(name = "DFM", precision = 22, scale = 0)
	public BigDecimal getDfm() {
		return this.dfm;
	}

	public void setDfm(BigDecimal dfm) {
		this.dfm = dfm;
	}

	@Column(name = "DIRECTION", length = 8)
	public String getDirection() {
		return this.direction;
	}

	public void setDirection(String direction) {
		this.direction = direction;
	}

	@Column(name = "DISTANCE2D", precision = 22, scale = 0)
	public BigDecimal getDistance2d() {
		return this.distance2d;
	}

	public void setDistance2d(BigDecimal distance2d) {
		this.distance2d = distance2d;
	}

	@Column(name = "DISTANCE3D", precision = 22, scale = 0)
	public BigDecimal getDistance3d() {
		return this.distance3d;
	}

	public void setDistance3d(BigDecimal distance3d) {
		this.distance3d = distance3d;
	}

	@Column(name = "ELEMENTID", length = 81)
	public String getElementid() {
		return this.elementid;
	}

	public void setElementid(String elementid) {
		this.elementid = elementid;
	}

	@Column(name = "ELEMENTTYPE", length = 24)
	public String getElementtype() {
		return this.elementtype;
	}

	public void setElementtype(String elementtype) {
		this.elementtype = elementtype;
	}

	@Column(name = "LICENSEE", length = 40)
	public String getLicensee() {
		return this.licensee;
	}

	public void setLicensee(String licensee) {
		this.licensee = licensee;
	}

	@Column(name = "OPERATOR", length = 40)
	public String getOperator() {
		return this.operator;
	}

	public void setOperator(String operator) {
		this.operator = operator;
	}

	@Override
	@Column(name = "OWNER", nullable = false, length = 16)
	public String getOwner() {
		return this.owner;
	}

	@Override
	public void setOwner(String owner) {
		this.owner = owner;
	}

	@Column(name = "PATHNAME", nullable = false, length = 40)
	public String getPathname() {
		return this.pathname;
	}

	public void setPathname(String pathname) {
		this.pathname = pathname;
	}

	@Column(name = "PATHOWNER", length = 40)
	public String getPathowner() {
		return this.pathowner;
	}

	public void setPathowner(String pathowner) {
		this.pathowner = pathowner;
	}

	@Column(name = "PATHTYPE", nullable = false, length = 16)
	public String getPathtype() {
		return this.pathtype;
	}

	public void setPathtype(String pathtype) {
		this.pathtype = pathtype;
	}

	@Column(name = "PATHTYPE2", length = 16)
	public String getPathtype2() {
		return this.pathtype2;
	}

	public void setPathtype2(String pathtype2) {
		this.pathtype2 = pathtype2;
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

	@Column(name = "PORTIDX1", length = 32)
	public String getPortidx1() {
		return this.portidx1;
	}

	public void setPortidx1(String portidx1) {
		this.portidx1 = portidx1;
	}

	@Column(name = "PORTIDX2", length = 32)
	public String getPortidx2() {
		return this.portidx2;
	}

	public void setPortidx2(String portidx2) {
		this.portidx2 = portidx2;
	}

	@Column(name = "RAININTENSITY", precision = 22, scale = 0)
	public BigDecimal getRainintensity() {
		return this.rainintensity;
	}

	public void setRainintensity(BigDecimal rainintensity) {
		this.rainintensity = rainintensity;
	}

	@Column(name = "RBERCONTRIBUTION", length = 24)
	public String getRbercontribution() {
		return this.rbercontribution;
	}

	public void setRbercontribution(String rbercontribution) {
		this.rbercontribution = rbercontribution;
	}

	@Column(name = "S1", length = 24)
	public String getS1() {
		return this.s1;
	}

	public void setS1(String s1) {
		this.s1 = s1;
	}

	@Column(name = "S10", length = 24)
	public String getS10() {
		return this.s10;
	}

	public void setS10(String s10) {
		this.s10 = s10;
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

	@Column(name = "TERRAINTYPE", length = 24)
	public String getTerraintype() {
		return this.terraintype;
	}

	public void setTerraintype(String terraintype) {
		this.terraintype = terraintype;
	}

	@Column(name = "TRAFFIC12", precision = 22, scale = 0)
	public BigDecimal getTraffic12() {
		return this.traffic12;
	}

	public void setTraffic12(BigDecimal traffic12) {
		this.traffic12 = traffic12;
	}

	@Column(name = "TRAFFIC21", precision = 22, scale = 0)
	public BigDecimal getTraffic21() {
		return this.traffic21;
	}

	public void setTraffic21(BigDecimal traffic21) {
		this.traffic21 = traffic21;
	}

	@Column(name = "UNAVAILABILITYCONTRIBUTION", length = 24)
	public String getUnavailabilitycontribution() {
		return this.unavailabilitycontribution;
	}

	public void setUnavailabilitycontribution(String unavailabilitycontribution) {
		this.unavailabilitycontribution = unavailabilitycontribution;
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



}