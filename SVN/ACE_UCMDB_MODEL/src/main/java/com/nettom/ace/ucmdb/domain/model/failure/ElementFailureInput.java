package com.nettom.ace.ucmdb.domain.model.failure;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.NetStatus;

public class ElementFailureInput implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 4978348235736475909L;
	private Set<String> failedSites = new HashSet<String>();
	private Set<String> failedNodes = new HashSet<String>();
	private Set<String> failedLinks = new HashSet<String>();
	private Set<String> failedBoards = new HashSet<String>();
	private Set<String> failedNodeInterfaces = new HashSet<String>();
	private List<NetStatus> listStatus = new ArrayList<NetStatus>();
	
	private FailerMode failerMode = FailerMode.OR;
	private boolean groupElementsPerTraffic = false;
	
	public enum FailerMode{
		AND, OR
	}
	
	public ElementFailureInput() {
		
	}
	
	public Set<String> getFailedSites() {
		return failedSites;
	}
	
	public void setFailedSites(Set<String> failedSites) {
		this.failedSites = failedSites;
	}
	
	public Set<String> getFailedNodes() {
		return failedNodes;
	}
	
	public void setFailedNodes(Set<String> failedNodes) {
		this.failedNodes = failedNodes;
	}
	
	public Set<String> getFailedLinks() {
		return failedLinks;
	}
	
	public void setFailedLinks(Set<String> failedLinks) {
		this.failedLinks = failedLinks;
	}
	
	public Set<String> getFailedBoards() {
		return failedBoards;
	}
	
	public void setFailedBoards(Set<String> failedBoards) {
		this.failedBoards = failedBoards;
	}
	
	public Set<String> getFailedNodeInterfaces() {
		return failedNodeInterfaces;
	}

	public void setFailedNodeInterfaces(Set<String> failedNodeInterfaces) {
		this.failedNodeInterfaces = failedNodeInterfaces;
	}

	public boolean isGroupElementsPerTraffic() {
		return groupElementsPerTraffic;
	}
	
	public void setGroupElementsPerTraffic(boolean groupElementsPerTraffic) {
		this.groupElementsPerTraffic = groupElementsPerTraffic;
	}
	
	public void addBoard(String boardId) {
		failedBoards.add(boardId);
	}
	
	public void addNE(String neId) {
		failedNodes.add(neId);
	}
	
	public void addLink(String linkId) {
		failedLinks.add(linkId);
	}
	
	public void addSite(String siteId) {
		failedSites.add(siteId);
	}

	public List<NetStatus> getListStatus() {
	    return listStatus;
    }

	public void setListStatus(List<NetStatus> listStatus) {
	    this.listStatus = listStatus;
    }

	public FailerMode getFailerMode() {
		return failerMode;
	}

	public void setFailerMode(FailerMode failerMode) {
		this.failerMode = failerMode;
	}	
}
