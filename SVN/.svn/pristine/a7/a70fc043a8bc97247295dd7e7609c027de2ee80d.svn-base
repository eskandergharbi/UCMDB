package com.nettom.ace.ucmdb.domain.model.network;

import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.LdpGracefulRestart;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.LspTriggerPolicy;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.TunnelMode;

public interface MplsNode {
	
	public String getId();
	
	public String getLsrId() ;
	public void setLsrId(String lsrId);

	public LspTriggerPolicy getLspTriggerPolicy();
	public void setLspTriggerPolicy(LspTriggerPolicy lspTriggerPolicy);
	
	public String getPrefixListId();
	public void setPrefixListId(String prefixListId);
	
	public String getBgpIp();
	public void setBgpIp(String bgpIp);

	public TunnelMode getTunnelMode();
	public void setTunnelMode(TunnelMode tunnelMode);

	public String getMd5Password();
	public void setMd5Password(String md5Password);

	public LdpGracefulRestart getLdpGracefulRestart();
	public void setLdpGracefulRestart(LdpGracefulRestart ldpGracefulRestart);
	
	public void fillMplsAttributes(MplsAttributes mplsAttributes);
}