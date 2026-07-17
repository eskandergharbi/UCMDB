package com.nettom.ace.ucmdb.domain.model.catalog.preferences;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.network.mpls.SpeedUnit;

/**
 * 
 * @author nsamman
 *
 */

@Entity(name = "SERVICE_BANDWIDTH")
public class ServiceBandwidth extends Followed {

	private static final long serialVersionUID = -1336958828558218788L;

	private String bwName;
	private BandwitdthTechnology techno;
	private Double capacity;
	private SpeedUnit unit;
	private String description;

	/**
	 * Default Constructor
	 */
	public ServiceBandwidth() {

	}

	public ServiceBandwidth(String id) {
		this.id = id;
	}

	public ServiceBandwidth(String id, String bwName) {
		this.id = id;
		this.bwName = bwName;
	}

	@Id
	@Column(name = "ID")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "BW_NAME")
	public String getBwName() {
		return bwName;
	}

	public void setBwName(String bwName) {
		this.bwName = bwName;
	}

	@Column(name = "TECHNO")
	@Enumerated(EnumType.STRING)
	public BandwitdthTechnology getTechno() {
		return techno;
	}

	public void setTechno(BandwitdthTechnology techno) {
		this.techno = techno;
	}

	@Column(name = "CAPACITY")
	public Double getCapacity() {
		return capacity;
	}

	public void setCapacity(Double capacity) {
		this.capacity = capacity;
	}

	@Column(name = "UNIT")
	@Enumerated(EnumType.STRING)
	public SpeedUnit getUnit() {
		return unit;
	}

	public void setUnit(SpeedUnit unit) {
		this.unit = unit;
	}

	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public String toString() {
		return bwName;
	}

	@Transient
	public static Set<String> getNamesSetByUpperCase(List<ServiceBandwidth> serviceBandwidths) {
		Set<String> serviceBandwidthNames = new HashSet<String>();
		if (serviceBandwidths == null)
			return serviceBandwidthNames;
		for (ServiceBandwidth serviceBandWidth : serviceBandwidths) {
			if (serviceBandWidth.getBwName() != null)
				serviceBandwidthNames.add(serviceBandWidth.getBwName().toUpperCase().trim());
		}
		return serviceBandwidthNames;
	}

	@Transient
	public static Map<String, ServiceBandwidth> getServiceBandwidthsByNameUpperCase(
			List<ServiceBandwidth> serviceBandwidths) {
		Map<String, ServiceBandwidth> res = new HashMap<String, ServiceBandwidth>();
		if (serviceBandwidths == null)
			return res;
		for (ServiceBandwidth serviceBandwidth : serviceBandwidths) {
			if (serviceBandwidth.getBwName() != null) {
				res.put(serviceBandwidth.getBwName().toUpperCase(), serviceBandwidth);
			}
		}
		return res;
	}

	@Transient
	public static Map<String, ServiceBandwidth> getServiceBandwidthsById(List<ServiceBandwidth> serviceBandwidths) {
		Map<String, ServiceBandwidth> res = new HashMap<String, ServiceBandwidth>();
		if (serviceBandwidths == null)
			return res;
		for (ServiceBandwidth serviceBandwidth : serviceBandwidths) {
			if (serviceBandwidth.getId() != null) {
				res.put(serviceBandwidth.getId(), serviceBandwidth);
			}
		}
		return res;
	}

	@Transient
	public static String getServiceBandwidthStatus(ServiceBandwidth oldServiceBandwidth,
			ServiceBandwidth newServiceBandwidth) {
		if (oldServiceBandwidth != null && newServiceBandwidth != null && oldServiceBandwidth.getId() != null
				&& newServiceBandwidth.getId() != null
				&& !oldServiceBandwidth.getId().equals(newServiceBandwidth.getId())
				&& oldServiceBandwidth.getCapacity() != null && newServiceBandwidth.getCapacity() != null
				&& oldServiceBandwidth.getUnit() != null && newServiceBandwidth.getUnit() != null) {

			Double srcFactor = oldServiceBandwidth.getUnit().getUnitToMpbsConversionFactor();
			Double targetFactor = newServiceBandwidth.getUnit().getUnitToMpbsConversionFactor();
			if (srcFactor != null && targetFactor != null) {
				Double oldValue = oldServiceBandwidth.getCapacity() * srcFactor;
				Double newValue = newServiceBandwidth.getCapacity() * targetFactor;
				String unit = " " + SpeedUnit.Mbps.toString();
				if (newValue > oldValue) {
					return "UPGRADE From " + oldValue + unit + " To " + newValue + unit;
				}
				if (newValue < oldValue) {
					return "DOWNGRADE From " + oldValue + unit + " To " + newValue + unit;
				}
			}
		}
		return null;
	}
}
