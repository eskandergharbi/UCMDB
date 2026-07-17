package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import javax.persistence.Column;
import javax.persistence.Entity;

import com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MplsPathMetricType;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MplsSignalingProtocol;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MplsTeIgpMetric;

@Entity
public class TunnelInterface extends LogicalInterface {
	
	private static final long serialVersionUID = 1L;
	
	private Boolean mplsTeBypassTunnel;
	private Boolean commit;
	private Boolean bandwidth;
	private Long holdTime;
	private MplsTeIgpMetric mplsTeIgpMetric;
	private Integer mplsTeIgpValue;
	private Integer mplsTeOrdinaryLspConstraint;
	private Boolean dynamicMplsTeOrdinaryLspConstraint;
	private String lspAttribute;
	private Boolean enableMplsTePassiveTunnel;
	private String pathname;
	private String secondaryPath;
	private MplsPathMetricType pathMetric;
	private Integer setupPriority;
	private Integer holdPriority;
	private String mplsProtectedInterface;
	private Integer label;
	private MplsSignalingProtocol mplsSignalingProtocol;
	private Integer tunnelId;
	private Boolean enableStatistic;
	private Boolean tunnelProtocolMplsTe;
	
	public TunnelInterface() {
		super();
		setLogicalInterfaceType(LogicalInterfaceType.TUNNEL);
	}
	
	@Column
	public Boolean getMplsTeBypassTunnel() {
		return mplsTeBypassTunnel;
	}
	
	public void setMplsTeBypassTunnel(Boolean mplsTeBypassTunnel) {
		this.mplsTeBypassTunnel = mplsTeBypassTunnel;
	}
	
	@Column
	public Boolean getCommit() {
		return commit;
	}
	
	public void setCommit(Boolean commit) {
		this.commit = commit;
	}
	
	@Column
	public Boolean getBandwidth() {
		return bandwidth;
	}
	
	public void setBandwidth(Boolean bandwidth) {
		this.bandwidth = bandwidth;
	}
	
	@Column
	public Long getHoldTime() {
		return holdTime;
	}
	
	public void setHoldTime(Long holdTime) {
		this.holdTime = holdTime;
	}
	
	@Column
	public MplsTeIgpMetric getMplsTeIgpMetric() {
		return mplsTeIgpMetric;
	}
	
	public void setMplsTeIgpMetric(MplsTeIgpMetric mplsTeIgpMetric) {
		this.mplsTeIgpMetric = mplsTeIgpMetric;
	}
	
	@Column
	public Integer getMplsTeIgpValue() {
		return mplsTeIgpValue;
	}
	
	public void setMplsTeIgpValue(Integer mplsTeIgpValue) {
		this.mplsTeIgpValue = mplsTeIgpValue;
	}
	
	@Column
	public Integer getMplsTeOrdinaryLspConstraint() {
		return mplsTeOrdinaryLspConstraint;
	}
	
	public void setMplsTeOrdinaryLspConstraint(Integer mplsTeOrdinaryLspConstraint) {
		this.mplsTeOrdinaryLspConstraint = mplsTeOrdinaryLspConstraint;
	}
	
	@Column(name = "TeOrdinaryLspConstraint")
	public Boolean getDynamicMplsTeOrdinaryLspConstraint() {
		return dynamicMplsTeOrdinaryLspConstraint;
	}
	
	public void setDynamicMplsTeOrdinaryLspConstraint(Boolean dynamicMplsTeOrdinaryLspConstraint) {
		this.dynamicMplsTeOrdinaryLspConstraint = dynamicMplsTeOrdinaryLspConstraint;
	}
	
	@Column
	public String getLspAttribute() {
		return lspAttribute;
	}
	
	public void setLspAttribute(String lspAttribute) {
		this.lspAttribute = lspAttribute;
	}
	
	@Column
	public Boolean getEnableMplsTePassiveTunnel() {
		return enableMplsTePassiveTunnel;
	}
	
	public void setEnableMplsTePassiveTunnel(Boolean enableMplsTePassiveTunnel) {
		this.enableMplsTePassiveTunnel = enableMplsTePassiveTunnel;
	}
	
	@Column
	public String getPathname() {
		return pathname;
	}
	
	public void setPathname(String pathname) {
		this.pathname = pathname;
	}
	
	@Column
	public String getSecondaryPath() {
		return secondaryPath;
	}
	
	public void setSecondaryPath(String secondaryPath) {
		this.secondaryPath = secondaryPath;
	}
	
	@Column
	public MplsPathMetricType getPathMetric() {
		return pathMetric;
	}
	
	public void setPathMetric(MplsPathMetricType pathMetric) {
		this.pathMetric = pathMetric;
	}
	
	@Column
	public Integer getSetupPriority() {
		return setupPriority;
	}
	
	public void setSetupPriority(Integer setupPriority) {
		this.setupPriority = setupPriority;
	}
	
	@Column
	public Integer getHoldPriority() {
		return holdPriority;
	}
	
	public void setHoldPriority(Integer holdPriority) {
		this.holdPriority = holdPriority;
	}
	
	@Column
	public String getMplsProtectedInterface() {
		return mplsProtectedInterface;
	}
	
	public void setMplsProtectedInterface(String mplsProtectedInterface) {
		this.mplsProtectedInterface = mplsProtectedInterface;
	}
	
	@Column
	public Integer getLabel() {
		return label;
	}
	
	public void setLabel(Integer label) {
		this.label = label;
	}
	
	@Column
	public Integer getTunnelId() {
		return tunnelId;
	}
	
	public void setTunnelId(Integer tunnelId) {
		this.tunnelId = tunnelId;
	}
	
	@Column
	public Boolean getEnableStatistic() {
		return enableStatistic;
	}
	
	public void setEnableStatistic(Boolean enableStatistic) {
		this.enableStatistic = enableStatistic;
	}
	
	@Column
	public Boolean getTunnelProtocolMplsTe() {
		return tunnelProtocolMplsTe;
	}
	
	public void setTunnelProtocolMplsTe(Boolean tunnelProtocolMplsTe) {
		this.tunnelProtocolMplsTe = tunnelProtocolMplsTe;
	}
	
	@Column
	public MplsSignalingProtocol getMplsSignalingProtocol() {
		return mplsSignalingProtocol;
	}
	
	public void setMplsSignalingProtocol(MplsSignalingProtocol mplsSignalingProtocol) {
		this.mplsSignalingProtocol = mplsSignalingProtocol;
	}
	
	@Override
	public void removeMplsConfiguration(){
		super.removeMplsConfiguration();
		setMplsTeBypassTunnel(null);
		setCommit(null);
		setBandwidth(null);
		setHoldTime(null);
		setMplsTeIgpMetric(null);
		setMplsTeIgpValue(null);
		setMplsTeOrdinaryLspConstraint(null);
		setDynamicMplsTeOrdinaryLspConstraint(null);
		setLspAttribute(null);
		setEnableMplsTePassiveTunnel(null);
		setPathname(null);
		setSecondaryPath(null);
		setPathMetric(null);
		setSetupPriority(null);
		setHoldPriority(null);
		setMplsProtectedInterface(null);
		setLabel(null);
		setMplsSignalingProtocol(null);
		setTunnelId(null);
		setEnableStatistic(null);
		setTunnelProtocolMplsTe(null);
	}
	
}