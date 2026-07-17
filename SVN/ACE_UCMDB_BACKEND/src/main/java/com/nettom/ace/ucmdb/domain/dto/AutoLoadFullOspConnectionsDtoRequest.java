package com.nettom.ace.ucmdb.domain.dto;
public class AutoLoadFullOspConnectionsDtoRequest {
	private String node1;
	private String node1Category;
	private String node2;
	private String node2Category;
	private String versionName;

	public void setNode1(String node1) {
		this.node1 = node1;
	}

	public void setNode1Category(String node1Category) {
		this.node1Category = node1Category;
	}

	public void setNode2(String node2) {
		this.node2 = node2;
	}

	public void setNode2Category(String node2Category) {
		this.node2Category = node2Category;
	}

	public void setVersionName(String versionName) {
		this.versionName = versionName;
	}

	public String getNode1() {
		return node1;
	}

	public String getNode1Category() {
		return node1Category;
	}

	public String getNode2() {
		return node2;
	}

	public String getNode2Category() {
		return node2Category;
	}

	public String getVersionName() {
		return versionName;
	}
}
