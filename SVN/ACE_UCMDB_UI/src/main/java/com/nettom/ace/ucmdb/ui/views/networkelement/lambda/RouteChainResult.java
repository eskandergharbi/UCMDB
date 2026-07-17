package com.nettom.ace.ucmdb.ui.views.networkelement.lambda;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaRoute;

public class RouteChainResult {

	private final List<InvLambdaRoute> routes;
	private final String startNodeName;
	private final String endNodeName;

	public RouteChainResult(List<InvLambdaRoute> routes, String startNodeName, String endNodeName) {
		this.routes = routes != null ? new ArrayList<>(routes) : new ArrayList<>();
		this.startNodeName = startNodeName;
		this.endNodeName = endNodeName;
	}

	public List<InvLambdaRoute> getRoutes() {
		return routes;
	}

	public String getStartNodeName() {
		return startNodeName;
	}

	public String getEndNodeName() {
		return endNodeName;
	}

    public boolean isEmpty() {
		return routes.isEmpty();
	}

	public int size() {
		return routes.size();
	}
}
