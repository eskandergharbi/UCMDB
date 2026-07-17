package com.nettom.ace.ucmdb.domain.model.transientinfo;

import java.io.Serializable;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.telecomNodePhyInfo.TelecomNodePhyInfo;

/**
 * @author majouz
 *
 */
public class TransientTelecomNode extends TransientGroupLabels implements Serializable{


	private static final long serialVersionUID = 1L;
	
	
	
	private int onSiteNumber = 0;
	private String parentTelecomComponent;
	private boolean hasDownStream = false;
	// used for bsc port demands
	private boolean isDirectlyOnPort = false;// not via dropInsert
	protected PossibleNodeType nodeType;
	private Site nodeSite;
	

	public TransientTelecomNode(TelecomNodeBean<?> telecomNode) {
		
		//telPhyInfo = NepTelecomNodePhyInfoFactory.INSTANCE().newPhyInfoInstance(telecomNode.getClass());
	}
	
	
	

	public int getOnSiteNumber() {
		return onSiteNumber;
	}
	

	public void setOnSiteNumber(int onSiteNumber) {
		this.onSiteNumber = onSiteNumber;
	}
	

	public String getParentTelecomComponent() {
		return parentTelecomComponent;
	}
	

	public void setParentTelecomComponent(String parentTelecomComponent) {
		this.parentTelecomComponent = parentTelecomComponent;
	}
	
	public boolean getHasDownStream() {
		return hasDownStream;
	}
	
	public void setHasDownStream(boolean hasDownStream) {
		this.hasDownStream = hasDownStream;
	}
	

	public boolean isDirectlyOnPort() {
		return isDirectlyOnPort;
	}
	

	public void setDirectlyOnPort(boolean isDirectlyOnPort) {
		this.isDirectlyOnPort = isDirectlyOnPort;
	}
	

	public PossibleNodeType getNodeType() {
		return nodeType;
	}
	

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}
	
	public Site getNodeSite() {
		return nodeSite;
	}
	
	public void setNodeSite(Site nodeSite) {
		this.nodeSite = nodeSite;
	}
	
}
