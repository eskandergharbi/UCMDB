package com.nettom.ace.ucmdb.domain.jasperreports;

import java.util.Date;

public class DecomissionedLinkInfo extends LinkInfo {
	
	private static final long serialVersionUID = 7053285356654624347L;
	
	private String username;
	private Date timestamp;
	
	public void init(String username, Date timestamp) {
		this.username = username;
		this.timestamp = timestamp;		
	}
	
	public void init(String username, Date timestamp, String localInterface,String localInterfaceCaption, String farSiteName, String farNEId, String farInterface,String farInterfaceCaption, String linkName, String linkId, boolean isMwLink) {
		super.init(localInterface, localInterfaceCaption, farSiteName, farNEId, farInterface, farInterfaceCaption, linkName, linkId, isMwLink);
		init(username, timestamp);
	}
	
	public DecomissionedLinkInfo() {
		
	}
	
	public DecomissionedLinkInfo(String username, Date timestamp) {
		init(username, timestamp);
	}
	
	public DecomissionedLinkInfo(String username, Date timestamp, String localInterface,String localInterfaceCaption, String farSiteName, String farNEId, String farInterface,String farInterfaceCaption, String linkName, String linkId, boolean isMwLink) {
		init(username, timestamp, localInterface, localInterfaceCaption, farSiteName, farNEId, farInterface, farInterfaceCaption, linkName, linkId, isMwLink);
	}
	
	public DecomissionedLinkInfo(String nodeType, String nodeId, DecomissionedLink dl) {
		
		String username = dl.getUsername();
		Date timestamp = dl.getDecomissionDate();
		String linkName = dl.getLinkName();
		String linkId = dl.getLinkId();
		boolean isMwLink = dl.isMicrowave();
		
		String localInterface = null, localInterfaceCaption = null, farSiteName = null,
				farNEId = null, farInterface = null, farInterfaceCaption = null;
		if(dl.matchNode1(nodeType, nodeId)) {
			localInterface = dl.getInterface1Name();
			localInterfaceCaption = dl.getInterface1Caption();
			farSiteName = dl.getSite2Name();
			farNEId = dl.getNode2Name();
			farInterface = dl.getInterface2Name();
			farInterfaceCaption = dl.getInterface2Caption();
		}
		else
		if(dl.matchNode2(nodeType, nodeId)) {
			localInterface = dl.getInterface2Name();
			localInterfaceCaption = dl.getInterface2Caption();
			farSiteName = dl.getSite1Name();
			farNEId = dl.getNode1Name();
			farInterface = dl.getInterface1Name();
			farInterfaceCaption = dl.getInterface1Caption();			
		}
		else
		throw new IllegalArgumentException(messageIllegalNodeMatch(nodeType, nodeId, dl));
		
		init(username, timestamp, localInterface, localInterfaceCaption, farSiteName, farNEId, farInterface, farInterfaceCaption, linkName, linkId, isMwLink);
	}

	
	private String messageIllegalNodeMatch(String nodeType, String nodeId, DecomissionedLink dl) {
		String format = "Node type=%s id=%s doesn't match node1(type=%s ; id=%s) nor node2(type=%s ; id=%s)";
		return String.format(format, nodeType, nodeId, dl.getNode1Type(), dl.getNode1Id(), dl.getNode2Type(), dl.getNode2Id());
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public Date getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(Date timestamp) {
		this.timestamp = timestamp;
	}

}

