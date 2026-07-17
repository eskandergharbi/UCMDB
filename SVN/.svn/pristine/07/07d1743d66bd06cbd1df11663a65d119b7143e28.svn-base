package com.nettom.ace.ucmdb.domain.model.network;

import java.io.Serializable;

import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.CloudTechnology;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.L2VpnType;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.SignalingProtocol;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VpnColor;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VpnCos;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VpnMode;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.VpnRouterInstance;

public class LightVPNRouterInstance implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 2299893698155011170L;
	private VpnRouterInstance view;
	private String rd;
	private String name;
	private SignalingProtocol signaling;
	private L2VpnType l2VpnType;
	private CloudTechnology cloudTechnology;
	private String rtImports;
	private String rtExports;
	
	public LightVPNRouterInstance(VpnRouterInstance view) {
		this.view = view;
	}
	
	public VpnRouterInstance getView() {
		return this.view;
	}
	
	public void setView(VpnRouterInstance view) {
		this.view = view;
	}
	
	public String getVpnId() {
		return this.view.getVpnId();
	}
	
	public void setVpnId(String vpnId) {
		this.view.setVpnId(vpnId);
	}
	
	public String getRd() {
		return this.rd;
	}
	
	public void setRd(String rd) {
		this.rd = rd;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public SignalingProtocol getSignaling() {
		return signaling;
	}
	
	public void setSignaling(SignalingProtocol signaling) {
		this.signaling = signaling;
	}
	
	public L2VpnType getL2VpnType() {
		
		return this.l2VpnType;
	}
	
	public void setL2VpnType(L2VpnType l2VpnType) {
		this.l2VpnType = l2VpnType;
	}
	
	public CloudTechnology getCloudTechnology() {
		return cloudTechnology;
	}
	
	public void setCloudTechnology(CloudTechnology cloudTechnology) {
		this.cloudTechnology = cloudTechnology;
	}
	
	public String getRouterId() {
		return this.view.getRouterId();
	}
	
	public void setRouterId(String routerId) {
		this.view.setRouterId(routerId);
	}
	
	public String getVersionId() {
		return this.view.getVersionId();
	}
	
	public void setVersionId(String versionId) {
		this.view.setVersionId(versionId);
	}
	
	public String getPeerIpaddress() {
		return this.view.getPeerIpaddress();
	}
	
	public void setPeerIpaddress(String peerIpaddress) {
		this.view.setPeerIpaddress(peerIpaddress);
	}
	
	public Integer getCeId() {
		return this.view.getCeId();
	}
	
	public void setCeId(Integer ceId) {
		this.view.setCeId(ceId);
	}
	
	public Integer getMultiHomingPreference() {
		return this.view.getMultiHomingPreference();
	}
	
	public void setMultiHomingPreference(Integer multiHomingPreference) {
		this.view.setMultiHomingPreference(multiHomingPreference);
	}
	
	public VpnMode getVpnmode() {
		return this.view.getVpnmode();
	}
	
	public void setVpnmode(VpnMode vpnmode) {
		this.view.setVpnmode(vpnmode);
	}
	
	public VpnCos getVpncos() {
		return this.view.getVpncos();
	}
	
	public void setVpncos(VpnCos vpncos) {
		this.view.setVpncos(vpncos);
	}
	
	public VpnColor getVpncolor() {
		return this.view.getVpncolor();
	}
	
	public void setVpncolor(VpnColor vpncolor) {
		this.view.setVpncolor(vpncolor);
	}
	
	public String getVpndomain() {
		return this.view.getVpndomain();
	}
	
	public void setVpndomain(String vpndomain) {
		this.view.setVpndomain(vpndomain);
	}
	
	 
	
	public Boolean getApplyLable() {
		return this.view.getApplyLabel();
	}
	
	public void setApplyLable(Boolean label) {
		this.view.setApplyLabel(label);
	}
	
	public String getRtImports() {
		return rtImports;
	}
	
	public void setRtImports(String rtImports) {
		this.rtImports = rtImports;
	}
	
	public String getRtExports() {
		return rtExports;
	}
	
	public void setRtExports(String rtExports) {
		this.rtExports = rtExports;
	}
	
}
