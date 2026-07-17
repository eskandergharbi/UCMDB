package com.nettom.ace.ucmdb.domain.model;

public abstract class Area extends Followed {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	protected String name;
	//	protected NpsNetwork network;
	protected String networkId;


	public Area() {
		super();

	}

	//	public Area(String areaname, NpsNetwork network) {
	//		this();
	//		this.name = areaname;
	//		this.network = network;
	//	}

	public Area(String areaname, String network) {
		this();
		this.name = areaname;
		this.networkId = network;
	}

	public Area(String id) {
		this();
		this.id = id;
	}

	@Override
	public String getId() {
		return this.id;
	}

	@Override
	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String areaname) {
		this.name = areaname;
	}


	public String getNetworkId() {
		return networkId;
	}

	public void setNetworkId(String networkId) {
		this.networkId = networkId;
	}

}
