package com.nettom.ace.ucmdb.domain.model.network;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity
@Table(name = "CONFIGURED_RING")
public class ConfiguredRing extends Followed implements NptObject<ConfiguredRing>, EntryWithObjectId {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	public enum RingCapacity {
		_1G("1G"), _10G("10G"), _40G("40G"), _100G("100G"), STM1("STM-1"), STM4("STM-4"), STM16("STM-16"),
		STM64("STM-64"), STM256("STM-256"), WDM("WDM");

		String displayName;

		RingCapacity(String dispalyName) {
			this.displayName = dispalyName;
		}

		public String toString() {
			return displayName;
		}

		public static RingCapacity ringCapacityFromString(String string) {
			if (string == null)
				return null;
			if (string.equalsIgnoreCase("1G"))
				return _1G;
			if (string.equalsIgnoreCase("10G"))
				return _10G;
			if (string.equalsIgnoreCase("40G"))
				return _40G;
			if (string.equalsIgnoreCase("100G"))
				return _100G;
			if (string.equalsIgnoreCase("STM-1"))
				return STM1;
			if (string.equalsIgnoreCase("STM-4"))
				return STM4;
			if (string.equalsIgnoreCase("STM-16"))
				return STM16;
			if (string.equalsIgnoreCase("STM-64"))
				return STM64;
			if (string.equalsIgnoreCase("STM-256"))
				return STM256;
			if (string.equalsIgnoreCase("WDM"))
				return WDM;

			return null;
		}
	};

	public enum RingTechnology {
		IP, MPLS, SDH, MW, WDM;

		public List<RingCapacity> predefinedCapacities() {

			switch (this) {
			case IP:
			case MPLS:
				return Arrays.asList(RingCapacity._1G, RingCapacity._10G, RingCapacity._40G, RingCapacity._100G);
			case SDH:
				return Arrays.asList(RingCapacity.STM1, RingCapacity.STM16, RingCapacity.STM64, RingCapacity.STM256);
			case WDM:
				return Arrays.asList(RingCapacity.WDM);
			default:
				return null;
			}
		}

		public static RingTechnology ringTechnologyFromString(String string) {
			if (string == null)
				return null;
			if (string.equalsIgnoreCase("ip"))
				return IP;
			if (string.equalsIgnoreCase("MPLS"))
				return MPLS;
			if (string.equalsIgnoreCase("SDH"))
				return SDH;
			if (string.equalsIgnoreCase("MW"))
				return MW;
			if (string.equalsIgnoreCase("WDM"))
				return WDM;
			return null;
		}

	};

	// Fields
	private String objectId;
	private String name;
	private RingTechnology ringTechnology;
	private RingCapacity namedCapacity;
	private Float realCapacity;
	private String versionId;
	private String description;

	// Constructors

	/** default constructor */
	public ConfiguredRing() {
	}

	public ConfiguredRing(String objectId, String name, RingTechnology ringTechnology, RingCapacity namedCapacity,
			Float realCapacity, String versionId, String description, String netStatus) {
		this.objectId = objectId;
		this.name = name;
		this.ringTechnology = ringTechnology;
		this.namedCapacity = namedCapacity;
		this.realCapacity = realCapacity;
		this.versionId = versionId;
		this.description = description;
		this.netStatus = netStatus;
	}

	/** minimal constructor */
	public ConfiguredRing(String id) {
		this.id = id;
	}

	public ConfiguredRing(String id, String objectId, String name, RingTechnology ringTechnology,
			RingCapacity namedCapacity, Float realCapacity, String description) {
		this.id = id;
		this.objectId = objectId;
		this.name = name;
		this.ringTechnology = ringTechnology;
		this.namedCapacity = namedCapacity;
		this.realCapacity = realCapacity;
		this.description = description;
	}

	public ConfiguredRing(String objectId, String name) {
		this.objectId = objectId;
		this.name = name;
	}

	// Property accessors
	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "RingId")
	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String ringId) {
		this.objectId = ringId;
	}

	@Column(name = "RingName")
	public String getName() {
		return name;
	}

	public void setName(String ringName) {
		this.name = ringName;
	}

	@Column(name = "RingTechnology")
	@Enumerated(EnumType.STRING)
	public RingTechnology getRingTechnology() {
		return ringTechnology;
	}

	public void setRingTechnology(RingTechnology ringTechnology) {
		this.ringTechnology = ringTechnology;
	}

	@Column(name = "NamedCapacity")
	@Enumerated(EnumType.STRING)
	public RingCapacity getNamedCapacity() {
		return namedCapacity;
	}

	public void setNamedCapacity(RingCapacity namedCapacity) {
		this.namedCapacity = namedCapacity;
	}

	@Column(name = "RealCapacity")
	public Float getRealCapacity() {
		return realCapacity;
	}

	public void setRealCapacity(Float realCapacity) {
		this.realCapacity = realCapacity;
	}

	@Column(name = "VersionId")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "Description")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	@Transient
	public String getEntryName() {
		return getName();
	}

	@Override
	@Transient
	public String getNptName() {
		return getName();
	}

	@Override
	public int compareTo(Object o) {
		if (o != null)
			return toString().compareTo(o.toString());
		return 0;
	}

	@Override
	@Transient
	public String getID_NPT() {
		return getId();
	}

	@Override
	@Transient
	public ConfiguredRing getNptView() {
		return this;
	}

	public String toString() {
		return getName();
	}

	@Transient
	public static List<PossibleNodeType> getPossibleNodeType() {
		List<PossibleNodeType> result = new ArrayList<PossibleNodeType>();
		result.add(PossibleNodeType.Router);
		result.add(PossibleNodeType.ADM);
		result.add(PossibleNodeType.IDU);
		result.add(PossibleNodeType.WDM);
		return result;
	}

	@Transient
	public static List<String> getNeCustomizedAttributesNames() {
		List<String> result = new ArrayList<String>();
		return result;
	}

	@Transient
	public static Map<String, ConfiguredRing> getConfiguredRingByUpperName(List<ConfiguredRing> configuredRings) {
		Map<String, ConfiguredRing> res = new HashMap<String, ConfiguredRing>();
		if (configuredRings == null)
			return res;
		for (ConfiguredRing configuredRing : configuredRings) {
			if (configuredRing.getName() != null) {
				res.put(configuredRing.getName().toUpperCase(), configuredRing);
			}
		}
		return res;
	}

	@Transient
	public static Map<String, ConfiguredRing> getConfiguredRingByUpperObjectID(List<ConfiguredRing> configuredRings) {
		Map<String, ConfiguredRing> res = new HashMap<String, ConfiguredRing>();
		if (configuredRings == null)
			return res;
		for (ConfiguredRing configuredRing : configuredRings) {
			if (configuredRing.getObjectId() != null) {
				res.put(configuredRing.getObjectId().toUpperCase(), configuredRing);
			}
		}
		return res;
	}

	@Transient
	public String getActualCapacity() {
		if (this.getRealCapacity() != null) {
			return getRealCapacity() == null ? "" : getRealCapacity() + "";
		}
		if (this.getNamedCapacity() != null) {
			return getNamedCapacity().toString();
		}
		return null;
	}

	public static PossibleNodeType getPossibleNodeTypeByRingTechnology(RingTechnology ringTechnology) {
		switch (ringTechnology) {
		case IP:
		case MPLS:
			return PossibleNodeType.Router;
		case MW:
			return PossibleNodeType.IDU;
		case SDH:
			return PossibleNodeType.ADM;
		case WDM:
			return PossibleNodeType.WDM;
		default:
			return null;
		}
	}

}
