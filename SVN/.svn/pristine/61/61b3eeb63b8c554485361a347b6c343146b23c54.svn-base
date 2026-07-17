package com.nettom.ace.ucmdb.domain.model.network;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.dimension.DimTrafficNode;

public abstract class TrafficSourceNode<T extends Followed> extends Node<T> implements DimTrafficNode{
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Fields
	protected String route = "";// level-1-links IDs
	protected String mplsNodeRoute = "";// node Ids from csg to masg
	
	// Constructors
	
	/** Default Constructor */
	public TrafficSourceNode() {
		super();
	}
	
	/** Minimal Constructor */
	public TrafficSourceNode(String id) {
		super(id);
	}
	
	public void addToRoute(String l1LinkID) {
		StringBuilder sb = new StringBuilder(route);
		if((!route.equals("")) && ((!route.endsWith("|"))))
			sb.append(":");
		sb.append(l1LinkID);
		route = sb.toString();
	}
	
	public void addNewRoute() {
		StringBuilder sb = new StringBuilder(route);
		if(!route.equals(""))
			sb.append("|");
		route = sb.toString();
	}
	
	public String getRoute() {
		return route;
	}
	
	public void setRoute(String route) {
		this.route = route;
	}
	
	public void addToMplsNodeRoute(String nodeID) {
		if(mplsNodeRoute == null)
			mplsNodeRoute = "";
		StringBuilder sb = new StringBuilder(mplsNodeRoute);
		if((!mplsNodeRoute.equals("")) && ((!mplsNodeRoute.endsWith("|"))))
			sb.append(":");
		sb.append(nodeID);
		mplsNodeRoute = sb.toString();
	}
	
	public void addNewMplsNodeRoute() {
		if(mplsNodeRoute == null)
			mplsNodeRoute = "";
		StringBuilder sb = new StringBuilder(mplsNodeRoute);
		if(!mplsNodeRoute.equals(""))
			sb.append("|");
		mplsNodeRoute = sb.toString();
	}
	
	public String getMplsNodeRoute() {
		return mplsNodeRoute;
	}
	
	public void setMplsNodeRoute(String mplsNodeRoute) {
		this.mplsNodeRoute = mplsNodeRoute;
	}
	
	
}
