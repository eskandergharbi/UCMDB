package com.nettom.ace.ucmdb.domain.model.network;

import java.io.Serializable;

import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.LdpGracefulRestart;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.LspTriggerPolicy;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.TunnelMode;

public class MplsAttributes implements Serializable {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// MPLS Attributes
	private String lsrId;// loopback interface id or management ip
	private LspTriggerPolicy lspTriggerPolicy = LspTriggerPolicy.ALL;
	private String prefixListId;
	private String bgpIp;
	private TunnelMode tunnelMode = TunnelMode.Uniform;
	private String md5Password;
	private LdpGracefulRestart ldpGracefulRestart = LdpGracefulRestart.Enable;
	
	//
	
	public MplsAttributes() {
		
	}
	
	public MplsAttributes(String lsrId, LspTriggerPolicy lspTriggerPolicy, String prefixListId, String bgpIp, TunnelMode tunnelMode, String md5Password, LdpGracefulRestart ldpGracefulRestart) {
		super();
		this.lsrId = lsrId;
		this.lspTriggerPolicy = lspTriggerPolicy;
		this.prefixListId = prefixListId;
		this.bgpIp = bgpIp;
		this.tunnelMode = tunnelMode;
		this.md5Password = md5Password;
		this.ldpGracefulRestart = ldpGracefulRestart;
	}
	
	public MplsAttributes(MplsNode mplsNode) {
		this(mplsNode.getLsrId(), mplsNode.getLspTriggerPolicy(), mplsNode.getPrefixListId(), mplsNode.getBgpIp(), mplsNode.getTunnelMode(), mplsNode.getMd5Password(), mplsNode
		        .getLdpGracefulRestart());
	}
	
	public MplsAttributes(String lsrId, String lspTriggerPolicy, String prefixListId, String bgpIp, String tunnelMode, String md5Password, String ldpGracefulRestart) {
		super();
		this.lsrId = lsrId;
		
		try
		{
			this.lspTriggerPolicy = LspTriggerPolicy.valueOf(lspTriggerPolicy);
		}
		catch(Exception e)
		{
		};
		
		this.prefixListId = prefixListId;
		this.bgpIp = bgpIp;
		
		try
		{
			this.tunnelMode = TunnelMode.valueOf(tunnelMode);
		}
		catch(Exception e)
		{
		};
		
		this.md5Password = md5Password;
		
		try
		{
			this.ldpGracefulRestart = LdpGracefulRestart.valueOf(ldpGracefulRestart);
		}
		catch(Exception e)
		{
		};
	}
	
	public String getLsrId() {
		return lsrId;
	}
	
	public void setLsrId(String lsrId) {
		this.lsrId = lsrId;
	}
	
	public LspTriggerPolicy getLspTriggerPolicy() {
		return lspTriggerPolicy;
	}
	
	public void setLspTriggerPolicy(LspTriggerPolicy lspTriggerPolicy) {
		this.lspTriggerPolicy = lspTriggerPolicy;
	}
	
	public TunnelMode getTunnelMode() {
		return tunnelMode;
	}
	
	public void setTunnelMode(TunnelMode tunnelMode) {
		this.tunnelMode = tunnelMode;
	}
	
	public String getMd5Password() {
		return md5Password;
	}
	
	public void setMd5Password(String md5Password) {
		this.md5Password = md5Password;
	}
	
	public LdpGracefulRestart getLdpGracefulRestart() {
		return ldpGracefulRestart;
	}
	
	public void setLdpGracefulRestart(LdpGracefulRestart ldpGracefulRestart) {
		this.ldpGracefulRestart = ldpGracefulRestart;
	}
	
	public String getPrefixListId() {
		return prefixListId;
	}
	
	public void setPrefixListId(String prefixListId) {
		this.prefixListId = prefixListId;
	}
	
	public String getBgpIp() {
		return bgpIp;
	}
	
	public void setBgpIp(String bgpIp) {
		this.bgpIp = bgpIp;
	}
	
}
