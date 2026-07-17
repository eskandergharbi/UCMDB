package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;

import org.springframework.data.annotation.Transient;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.CommandLineProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPPeer.PeerCommand;

@Entity
@Table(name = "VPNV4_FAMILY")
public class VPNV4Family extends BGPFamily implements CommandLineProtocol {
	
	private static final long serialVersionUID = 1L;
	 private Boolean autFrr;
	 private BestRoute bestRoute;
	 private Long defaultLocalPreference;
	 private Long defaultMed;
	 private String filterPolicyImport;
	 private String filterPolicyExport;
	 private String nextHopRecursiveLookup;
	 private Boolean vpnTarget;
	 private String clusterId;
	 private String rrFilter;
 				 private String versionId;
	             private String bgpId;
	
	 private String commandLine;
	
	public VPNV4Family() {
		super();
	}
	
	public VPNV4Family(String id) {
		super();
		this.id = id;
	}
	
	@Column(name = "VPNV4_FAMILY_ID")
	@Id
	public String getId() {
		return super.getId();
	}
	
	 	
	@Column(name = "AUTO_FRR")
	public Boolean getAutFrr() {
		return autFrr;
	}
	
	@Column(name = "BEST_ROUTE")
	@Enumerated(EnumType.STRING)
	public BestRoute getBestRoute() {
		return bestRoute;
	}
	
	@Column(name = "DEFAULT_LOCAL_PREFERENCE")
	public Long getDefaultLocalPreference() {
		return defaultLocalPreference;
	}
	
	@Column(name = "DEFAULT_MED")
	public Long getDefaultMed() {
		return defaultMed;
	}
	
	@Column(name = "FILTER_POLICY_IMPORT")
	public String getFilterPolicyImport() {
		return filterPolicyImport;
	}
	
	@Column(name = "FILTER_POLICY_EXPORT")
	public String getFilterPolicyExport() {
		return filterPolicyExport;
	}
	
	@Column(name = "NEXT_HOP_RECURSIVE_LOOKUP")
	public String getNextHopRecursiveLookup() {
		return nextHopRecursiveLookup;
	}
	
	@Column(name = "VPN_TARGET")
	public Boolean getVpnTarget() {
		return vpnTarget;
	}
	
	@Column(name = "CLUSTER_ID")
	public String getClusterId() {
		return clusterId;
	}
	
	@Column(name = "RR_FILTER")
	public String getRrFilter() {
		return rrFilter;
	}
	
	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}
	
	@Column(name = "BGP_ID")
	public String getBgpId() {
		return bgpId;
	}
	
	public void setAutFrr(Boolean autFrr) {
		this.autFrr = autFrr;
	}
	
	public void setBestRoute(BestRoute bestRoute) {
		this.bestRoute = bestRoute;
	}
	
	public void setDefaultLocalPreference(Long defaultLocalPreference) {
		this.defaultLocalPreference = defaultLocalPreference;
	}
	
	public void setDefaultMed(Long defaultMed) {
		this.defaultMed = defaultMed;
	}
	
	public void setFilterPolicyImport(String filterPolicyImport) {
		this.filterPolicyImport = filterPolicyImport;
	}
	
	public void setFilterPolicyExport(String filterPolicyExport) {
		this.filterPolicyExport = filterPolicyExport;
	}
	
	public void setNextHopRecursiveLookup(String nextHopRecursiveLookup) {
		this.nextHopRecursiveLookup = nextHopRecursiveLookup;
	}
	
	public void setVpnTarget(Boolean vpnTarget) {
		this.vpnTarget = vpnTarget;
	}
	
	public void setClusterId(String clusterId) {
		this.clusterId = clusterId;
	}
	
	public void setRrFilter(String rrFilter) {
		this.rrFilter = rrFilter;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	public void setBgpId(String bgpId) {
		this.bgpId = bgpId;
	}
	
	public enum BestRoute {
		AS_PATH_IGNORE, MED_CONFEDERATION, MED_NONE_AS_MAXIMUM;
	}
 	@Column(name="CommandLine")
	@Lob
    public String getCommandLine() {
		return commandLine;
    }

    public void setCommandLine(String commandLine) {
	    this.commandLine = commandLine;
    }
    
    @Transient
	public static PeerCommand[] getAcceptablePeerCommand() {
		PeerCommand[] res = new PeerCommand[] { PeerCommand.IP_PREFIX, PeerCommand.NEXT_HOP_LOCAL, PeerCommand.PREFERRED_VALUE, PeerCommand.PUBLIC_AS_ONLY, PeerCommand.REFLECT_CLIENT,
		        PeerCommand.ROUTE_LIMIT, PeerCommand.ROUTE_POLICY, PeerCommand.UPE, PeerCommand.ENABLE, PeerCommand.ADVERTISE_COMMUNITY, PeerCommand.ADVERTISE_EXT_COMMUNITY,
		        PeerCommand.DEFAULT_ORIGINATE_VPN_INSTANCE, PeerCommand.FILTER_POLICY, PeerCommand.GROUP };
		return res;
	}
}