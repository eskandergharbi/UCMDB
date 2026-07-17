package com.nettom.ace.ucmdb.ui.common;

import com.vaadin.flow.router.QueryParameters;

public class NavigationParam {

	private String location;
	private QueryParameters queryParameters;
	private String actionId;

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public QueryParameters getQueryParameters() {
		return queryParameters;
	}

	public void setQueryParameters(QueryParameters queryParameters) {
		this.queryParameters = queryParameters;
	}

	public String getActionId() {
		return actionId;
	}

	public void setActionId(String actionId) {
		this.actionId = actionId;
	}
}
