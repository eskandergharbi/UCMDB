package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.CommandLineProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPRoutingProtocol.RoutingProtocolEnum;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.VPNV4Family.BestRoute;

@Entity
@Table(name = "UNICAST_ATTRIBUTES_FAMILY")
public class UnicastAttributesFamily extends BGPFamily implements CommandLineProtocol {

	private static final long serialVersionUID = 1L;
	private String versionId;
	private String bgpId;

	private String clusterId;
	private Boolean activeRouteAdvertise = false;
	private Boolean autoFrr = false;
	private BestRoute bestRouteAlgorithm;
	private Long defaultLocalPreference;
	private Long defaultMed;
	private Boolean defaultRoute;
	private String filterPolicyImport;
	private String filterPolicyExport;
	private RoutingProtocolEnum protocol;
	private Integer processId;
	private String nexthopRecursive;
	private Integer lookup;
	private String preference;

	private String commandLine;
	private String preferenceType = "";

	public UnicastAttributesFamily() {
		super();
	}

	public UnicastAttributesFamily(String id) {
		super();
		this.id = id;
	}

	@Column(name = "UNICAST_ATTRIBUTES_FAMILY_ID")
	@Id
	public String getId() {
		return super.getId();
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "BGP_ID")
	public String getBgpId() {
		return bgpId;
	}

	public void setBgpId(String bgpId) {
		this.bgpId = bgpId;
	}

	@Column(name = "CLUSTER_ID")
	public String getClusterId() {
		return clusterId;
	}

	public void setClusterId(String clusterId) {
		this.clusterId = clusterId;
	}

	@Column(name = "COMMAND_LINE")
	@Lob
	public String getCommandLine() {
		return commandLine;
	}

	public void setCommandLine(String commandLine) {
		this.commandLine = commandLine;
	}

	@Column(name = "ACTIVE_ROUTE_ADVERTISE")
	public Boolean getActiveRouteAdvertise() {
		return activeRouteAdvertise;
	}

	public void setActiveRouteAdvertise(Boolean activeRouteAdvertise) {
		this.activeRouteAdvertise = activeRouteAdvertise;
	}

	@Column(name = "AUTO_FRR")
	public Boolean getAutoFrr() {
		return autoFrr;
	}

	public void setAutoFrr(Boolean autoFrr) {
		this.autoFrr = autoFrr;
	}

	@Column(name = "BESTROUTE")
	@Enumerated(EnumType.STRING)
	public BestRoute getBestRouteAlgorithm() {
		return bestRouteAlgorithm;
	}

	public void setBestRouteAlgorithm(BestRoute bestRouteAlgorithm) {
		this.bestRouteAlgorithm = bestRouteAlgorithm;
	}

	@Column(name = "defaultLocalPreference")
	public Long getDefaultLocalPreference() {
		return defaultLocalPreference;
	}

	public void setDefaultLocalPreference(Long defaultLocalPreference) {
		this.defaultLocalPreference = defaultLocalPreference;
	}

	@Column(name = "defaultMed")
	public Long getDefaultMed() {
		return defaultMed;
	}

	public void setDefaultMed(Long defaultMed) {
		this.defaultMed = defaultMed;
	}

	@Column(name = "defaultRoute")
	public Boolean getDefaultRoute() {
		return defaultRoute;
	}

	public void setDefaultRoute(Boolean defaultRoute) {
		this.defaultRoute = defaultRoute;
	}

	@Column(name = "filterPolicyImport")
	public String getFilterPolicyImport() {
		return filterPolicyImport;
	}

	public void setFilterPolicyImport(String filterPolicyImport) {
		this.filterPolicyImport = filterPolicyImport;
	}

	@Column(name = "filterPolicyExport")
	public String getFilterPolicyExport() {
		return filterPolicyExport;
	}

	public void setFilterPolicyExport(String filterPolicyExport) {
		this.filterPolicyExport = filterPolicyExport;
	}

	@Column(name = "ROUTE_PROTOCOL")
	@Enumerated(EnumType.STRING)
	public RoutingProtocolEnum getProtocol() {
		return protocol;
	}

	public void setProtocol(RoutingProtocolEnum protocol) {
		this.protocol = protocol;
	}

	@Column(name = "processId")
	public Integer getProcessId() {
		return processId;
	}

	public void setProcessId(Integer processId) {
		this.processId = processId;
	}

	@Column(name = "nexthopRecursive")
	public String getNexthopRecursive() {
		return nexthopRecursive;
	}

	public void setNexthopRecursive(String nexthopRecursive) {
		this.nexthopRecursive = nexthopRecursive;
	}

	@Column(name = "LOOKUP")
	public Integer getLookup() {
		return lookup;
	}

	public void setLookup(Integer lookup) {
		this.lookup = lookup;
	}

	@Column(name = "PREFERENCE")
	public String getPreference() {
		return preference;
	}

	public void setPreference(String preference) {
		this.preference = preference;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Transient
	public void copy(UnicastAttributesFamily unicastAttributesFamily) {
		setBgpId(unicastAttributesFamily.getBgpId());
		setVersionId(unicastAttributesFamily.getVersionId());
		setClusterId(unicastAttributesFamily.getClusterId());
		setActiveRouteAdvertise(unicastAttributesFamily.getActiveRouteAdvertise());
		setAutoFrr(unicastAttributesFamily.getAutoFrr());
		setBestRouteAlgorithm(unicastAttributesFamily.getBestRouteAlgorithm());
		setDefaultLocalPreference(unicastAttributesFamily.getDefaultLocalPreference());
		setDefaultMed(unicastAttributesFamily.getDefaultMed());
		setDefaultRoute(unicastAttributesFamily.getDefaultRoute());
		setFilterPolicyImport(unicastAttributesFamily.getFilterPolicyImport());
		setFilterPolicyExport(unicastAttributesFamily.getFilterPolicyExport());
		setProtocol(unicastAttributesFamily.getProtocol());
		setProcessId(unicastAttributesFamily.getProcessId());
		setNexthopRecursive(unicastAttributesFamily.getNexthopRecursive());
		setLookup(unicastAttributesFamily.getLookup());
		setPreference(unicastAttributesFamily.getPreference());
		setPreferenceType(unicastAttributesFamily.getPreferenceType());
		setDumpsScript(unicastAttributesFamily.getDumpsScript());
		setCommandLine(unicastAttributesFamily.getCommandLine());
	}

	@Column(name = "PREFERENCEVALUE")
	public String getPreferenceType() {
		if (preferenceType != null)
			return preferenceType;
		return "";
	}

	public void setPreferenceType(String preferenceType) {
		this.preferenceType = preferenceType;
	}
}