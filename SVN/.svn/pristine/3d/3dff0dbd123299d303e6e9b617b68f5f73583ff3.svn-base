package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NptObjectEntry;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TranceiverMode;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine.ConnectorType;

@Entity
@Table(name = "TRANCEIVER")
@Cacheable
public class Tranceiver extends Followed implements Comparable<Tranceiver> ,IElementWithAdditionalInfo, NptObjectEntry{
	
	private static final long serialVersionUID = 1L;
	
	private String tranceiverCode;
	private String realType;
	private Integer linkBudget;
	private String catalogId;
	private TranceiverMode mode;
	private Float loss, osnrTolerance;
	private Float chromaticDispersion;
	private Float frequency;
	private Integer lambda;
	private Float distance;
	private String acronym;
	private String partnumber;
	private String softwareVersion;
		
	private Integer channel;
		
	private Float dispersionTolerance;
	private Float maxOpPwrOutput;
	private Float maxOptRecSensibility;
	private Float maxOutExtinction;
	private Float maxPwrConsumption;
	private Float minOptRecSensibility;
	private Float minOptPwrOutput;
	private Float minOutExtinction;
	private Float minPwrConsumption;
	
	private PortMeduimType transceiverMeduimType;
	private ConnectorType connector;
	
	private String manufacturer;
	private String internalPartNumber;
	private String elementDescription;
	
	public Tranceiver() {
		super();
	}
	
	public Tranceiver(String id) {
		super();
		this.id = id;
	}
	
	@Id
	@Column(name = "tranceiverid", nullable = false)
	public String getId() {
		return id;
	}
	
	@Column(name = "tranceivercode", nullable = false)
	public String getTranceiverCode() {
		return tranceiverCode;
	}
	
	public void setTranceiverCode(String tranceiverCode) {
		this.tranceiverCode = tranceiverCode;
	}
	
	@Column(name = "transmissiontype")
	public String getRealType() {
		return realType;
	}
	
	public void setRealType(String realType) {
		this.realType = realType;
	}
	
	@Column(name = "linkbudget")
	public Integer getLinkBudget() {
		return linkBudget;
	}
	
	public void setLinkBudget(Integer linkBudget) {
		this.linkBudget = linkBudget;
	}
	

	@Column(name = "catalogid")
	public String getCatalogId() {
		return catalogId;
	}
	
	public void setCatalogId(String catalogId) {
		this.catalogId = catalogId;
	}
	
	
	@Override
	public String toString() {
		return tranceiverCode;
	}
	
	@Override
	public int compareTo(Tranceiver o) {
		
		if(o != null)
			return toString().compareTo(o.toString());
		return -1;
	}
	
	@Column(name = "tranceivermode")
	public TranceiverMode getMode() {
		return mode;
	}
	
	public void setMode(TranceiverMode mode) {
		this.mode = mode;
	}
	
	@Transient
	public List<NodeInterfaceType> getRealTypes() {
		List<NodeInterfaceType> types = new ArrayList<NodeInterfaceType>();
		String typesDesc = getRealType();
		String[] allTypes = (typesDesc != null  ? typesDesc : "").split(";");
		for (String type : allTypes)
		{
			NodeInterfaceType nit = NodeInterfaceType.valueOfNodeInterface(type);
			if(nit != null)
				types.add(nit);
		}
		return types;
	}
	
	@Column(name = "minOptPwrOutput")
	public Float getMinOptPwrOutput() {
		return minOptPwrOutput;
	}
	
	public void setMinOptPwrOutput(Float minOptPwrOutput) {
		this.minOptPwrOutput = minOptPwrOutput;
	}
	
	@Column(name = "minOptRecSensibility")
	public Float getMinOptRecSensibility() {
		return minOptRecSensibility;
	}
	
	public void setMinOptRecSensibility(Float minOptRecSensibility) {
		this.minOptRecSensibility = minOptRecSensibility;
	}
	
	@Column(name = "loss")
	public Float getLoss() {
		return loss;
	}
	
	public void setLoss(Float loss) {
		this.loss = loss;
	}
	
	@Column(name = "chromaticDispersion")
	public Float getChromaticDispersion() {
		return chromaticDispersion;
	}
	
	public void setChromaticDispersion(Float chromaticDispersion) {
		this.chromaticDispersion = chromaticDispersion;
	}
	
	@Column(name = "frequency", nullable = true)
	public Float getFrequency() {
		return frequency;
	}
	
	public void setFrequency(Float frequency) {
		this.frequency = frequency;
	}
	
	@Column(name = "lambda")
	public Integer getLambda() {
		return lambda;
	}
	
	public void setLambda(Integer lambda) {
		this.lambda = lambda;
	}

	@Column(name = "osnrTolerance")
	public Float getOsnrTolerance() {
		return osnrTolerance;
	}
	
	public void setOsnrTolerance(Float osnrTolerance) {
		this.osnrTolerance = osnrTolerance;
	}
	
	@Column(name = "distance")
	public Float getDistance() {
		return distance;
	}
	
	public void setDistance(Float distance) {
		this.distance = distance;
	}

	@Column(name="acronym")
	public String getAcronym() {
    	return acronym;
    }

	public void setAcronym(String acronym) {
    	this.acronym = acronym;
    }

	@Column(name="partnumber")
	public String getPartNumber() {
    	return partnumber;
    }

	public void setPartNumber(String partnumber) {
    	this.partnumber = partnumber;
    }

	@Column(name="softwareVersion")
	public String getSoftwareVersion() {
    	return softwareVersion;
    }

	public void setSoftwareVersion(String softwareVersion) {
    	this.softwareVersion = softwareVersion;
    }

	@Column(name="channel")
	public Integer getChannel() {
    	return channel;
    }

	public void setChannel(Integer channel) {
    	this.channel = channel;
    }

	@Column(name="dispersionTolerance")
	public Float getDispersionTolerance() {
    	return dispersionTolerance;
    }

	public void setDispersionTolerance(Float dispersionTolerance) {
    	this.dispersionTolerance = dispersionTolerance;
    }

	@Column(name="maxOpPwrOutput")
	public Float getMaxOpPwrOutput() {
    	return maxOpPwrOutput;
    }

	public void setMaxOpPwrOutput(Float maxOpPwrOutput) {
    	this.maxOpPwrOutput = maxOpPwrOutput;
    }

	@Column(name="maxOptRecSensibility")
	public Float getMaxOptRecSensibility() {
    	return maxOptRecSensibility;
    }

	public void setMaxOptRecSensibility(Float maxOptRecSensibility) {
    	this.maxOptRecSensibility = maxOptRecSensibility;
    }

	@Column(name="maxOutExtinction")
	public Float getMaxOutExtinction() {
    	return maxOutExtinction;
    }

	public void setMaxOutExtinction(Float maxOutExtinction) {
    	this.maxOutExtinction = maxOutExtinction;
    }

	@Column(name="maxPwrConsumption")
	public Float getMaxPwrConsumption() {
    	return maxPwrConsumption;
    }

	public void setMaxPwrConsumption(Float maxPwrConsumption) {
    	this.maxPwrConsumption = maxPwrConsumption;
    }

	@Column(name="minOutExtinction")
	public Float getMinOutExtinction() {
    	return minOutExtinction;
    }

	public void setMinOutExtinction(Float minOutExtinction) {
    	this.minOutExtinction = minOutExtinction;
    }

	@Column(name="minPwrConsumption")
	public Float getMinPwrConsumption() {
    	return minPwrConsumption;
    }

	public void setMinPwrConsumption(Float minPwrConsumption) {
    	this.minPwrConsumption = minPwrConsumption;
    }

	@Column(name="transceiverMeduimType")
	@Enumerated(EnumType.STRING)
	public PortMeduimType getTransceiverMeduimType() {
    	return transceiverMeduimType;
    }

	public void setTransceiverMeduimType(PortMeduimType transceiverMeduimType) {
    	this.transceiverMeduimType = transceiverMeduimType;
    }

	@Column(name="connector")
	@Enumerated(EnumType.STRING)
	public ConnectorType getConnector() {
    	return connector;
    }

	public void setConnector(ConnectorType connector) {
    	this.connector = connector;
    }
	
	@Transient
	public List<NodeInterfaceType> getListNodeInterfaceType() {
		List<NodeInterfaceType> types = new ArrayList<NodeInterfaceType>();
		if(getRealType() == null)
			return types;
		
		String[] allTypes = getRealType().split(";");
		for (String type : allTypes)
		{
			NodeInterfaceType nodeInterfaceType = NodeInterfaceType.valueOfNodeInterface(type);
			if(nodeInterfaceType != null)
				types.add(nodeInterfaceType);
		}
		return types;
	}

	 
	@Transient
	@Override
	@XmlTransient
	public String getElementName() {
		return getTranceiverCode();
	}
	@Transient
	@Override
	@XmlTransient
	public String getElementId() {
		return getId();
	}
	@Transient
	@Override
	@XmlTransient
	public String getEntryName() {
		return getTranceiverCode();
	}
	@Transient
	@Override
	@XmlTransient
	public String getID_NPT() {
		return getId();
	}

	
	@Column(name = "manufacturerid")
	@XmlIDREF
	public String getManufacturer() {
		return manufacturer;
	}
	
	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}
	
	@Column(name = "ELEMENT_DESCRIPTION")
	public String getElementDescription() {
		return elementDescription;
	}
	public void setElementDescription(String elementDescription) {
		this.elementDescription = elementDescription;
	}
	
	@Column(name = "INTERNAL_PART_NUMBER")
	public String getInternalPartNumber() {
		return internalPartNumber;
	}
	public void setInternalPartNumber(String internalPartNumber) {
		this.internalPartNumber = internalPartNumber;
	}
	

}