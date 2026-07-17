package com.nettom.ace.ucmdb.domain.model.network.zone;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.Area;

@Entity
@Table(name = "AREA")
public class NpsArea extends Area {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	protected String abbreviation;
	protected String parentAreaId;
	protected Integer areaLevel;

	// Constructors
	/** Default Constructor */
	public NpsArea() {
		super();
	}

	/** Minimal Constructor */
	public NpsArea(String id) {
		super(id);
	}

	public NpsArea(String name, String abbreviation, String parentAreaId, Integer areaLevel) {
		this.name = name;
		this.abbreviation = abbreviation;
		this.parentAreaId = parentAreaId;
		this.areaLevel = areaLevel;
	}

	@Override
	@Id
	@Column(name = "AREA_ID", unique = true, nullable = false, length = 32)
	public String getId() {
		return this.id;
	}

	@Override
	public void setId(String id) {
		this.id = id;
	}

	@Override
	@Column(name = "NAME", length = 32)
	@PropertyUI(displayName = "Name", order = 0)
	public String getName() {
		return name;
	}

	@Override
	public void setName(String areaname) {
		this.name = areaname;
	}

	@Override
	@Column(name = "network_id", nullable = false)
	public String getNetworkId() {

		return networkId;
	}

	@Override
	public void setNetworkId(String _networkId) {
		this.networkId = _networkId;
	}

	@Column(name = "PARENT_AREA_ID")
	@PropertyUI(displayName = "Parent Area Id", order = 1)
	public String getParentAreaId() {
		return parentAreaId;
	}

	public void setParentAreaId(String parentAreaId) {
		this.parentAreaId = parentAreaId;
	}
	
	@Column(name = "AREA_LEVEL")
	@PropertyUI(displayName = "Area Level", order = 2)
	public Integer getAreaLevel() {
		return areaLevel;
	}

	public void setAreaLevel(Integer areaLevel) {
		this.areaLevel = areaLevel;
	}

	@Column(name = "abbreviation")
	@PropertyUI(displayName = "Abbreviation", order = 3)
	public String getAbbreviation() {
		return abbreviation;
	}

	public void setAbbreviation(String abbreviation) {
		this.abbreviation = abbreviation;
	}

	@Override
	public String toString() {
		return getName();
	}

	@Transient
	public static Map<String, NpsArea> getAreasById(Collection<NpsArea> areas) {
		Map<String, NpsArea> res = new HashMap<String, NpsArea>();
		if (areas != null) {
			for (NpsArea area : areas) {
				res.put(area.getId(), area);
			}
		}
		return res;
	}

	@Transient
	public static Map<String, NpsArea> getAreasByUpperName(Collection<NpsArea> areas) {
		Map<String, NpsArea> res = new HashMap<String, NpsArea>();
		if (areas != null) {
			for (NpsArea area : areas) {
				if (area.getName() != null)
					res.put(area.getName().toUpperCase(), area);
			}
		}
		return res;
	}

}