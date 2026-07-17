package com.nettom.ace.ucmdb.domain.model.dwdm.lambda;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
@Entity
@Table(name = "LAMBDAROUTE")
public class LambdaRoute extends Followed {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private String name;
	private String startNodeId;
	private String endNodeId;
	private String startLineInterface;
	private String endLineInterface;
	private String versionId;
	private String lambda;
	private Float frequency;
	private LambdaMode mode = LambdaMode.COMPLETE;
	private Float congestionThreshold = 100F;
	private LambdaLevel lambdaLevel;
	private String serviceRate;

	private Map<Integer, LambdaRouteHop> mainRouteHops = new TreeMap<Integer, LambdaRouteHop>();
	private Map<Integer, LambdaRouteHop> reverseRouteHops = new TreeMap<Integer, LambdaRouteHop>();
	
	private Map<Integer, LambdaRouteHop> protectMainRouteHops = new TreeMap<Integer, LambdaRouteHop>();
	private Map<Integer, LambdaRouteHop> protectReverseRouteHops = new TreeMap<Integer, LambdaRouteHop>();
	
	public enum LambdaMode {
		COMPLETE,
		MAINTENANCE_TRLINK,
		MAINTENANCE_SIGNALFLOW,
		MAINTENANCE_TRLINK_SIGNALFLOW;
		
		public String toString() {
			
			switch (this)
			{
				case COMPLETE:
					return "Complete";
				case MAINTENANCE_TRLINK:
					return "Maintenace TrLink";				
				case MAINTENANCE_SIGNALFLOW:
					return "Maintenace Signal Flow";				
				case MAINTENANCE_TRLINK_SIGNALFLOW:
					return "Maintenace TrLink Signal Flow";				
				default:
					return "Complete";
			}
		}
	}
	
	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "StartNodeId")
	public String getStartNodeId() {
		return startNodeId;
	}
	
	public void setStartNodeId(String startNodeId) {
		this.startNodeId = startNodeId;
	}
	
	@Column(name = "EndNodeId")
	public String getEndNodeId() {
		return endNodeId;
	}
	
	public void setEndNodeId(String endNodeId) {
		this.endNodeId = endNodeId;
	}
	
	@Column(name = "NAME")
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Column(name = "LAMBDA")
	public String getLambda() {
		return lambda;
	}
	
	public void setLambda(String lambda) {
		this.lambda = lambda;
	}
	
	@Column(name = "StartLineInterface")
	public String getStartLineInterface() {
		return startLineInterface;
	}
	
	public void setStartLineInterface(String startLineInterface) {
		this.startLineInterface = startLineInterface;
	}
	
	@Column(name = "EndLineInterface")
	public String getEndLineInterface() {
		return endLineInterface;
	}
	
	public void setEndLineInterface(String endLineInterface) {
		this.endLineInterface = endLineInterface;
	}
	
	@Column(name = "lambdamode")
	@Enumerated(EnumType.STRING)
	public LambdaMode getMode() {
		return this.mode;
	}

	public void setMode(LambdaMode mode) {
		this.mode = mode;
	}
	
	@Column(name = "congestionthreshold")
	public Float getCongestionThreshold() {
		return congestionThreshold;
	}
	
	public void setCongestionThreshold(Float congestionThreshold) {
		this.congestionThreshold = congestionThreshold;
	}
	
	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (!(o instanceof LambdaRoute)) return false;
		LambdaRoute that = (LambdaRoute) o;
		return java.util.Objects.equals(name, that.name)
			&& java.util.Objects.equals(mainRouteHops, that.mainRouteHops)
			&& java.util.Objects.equals(reverseRouteHops, that.reverseRouteHops)
			&& java.util.Objects.equals(protectMainRouteHops, that.protectMainRouteHops)
			&& java.util.Objects.equals(protectReverseRouteHops, that.protectReverseRouteHops);
	}

	@Override
	public int hashCode() {
		return java.util.Objects.hash(name);
	}

	@Column(name = "frequency")
	public Float getFrequency() {
		return frequency;
	}

	public void setFrequency(Float frequency) {
		this.frequency = frequency;
	}
	
	@Transient
	public String getServiceRate() {
		return serviceRate;
	}

	public void setServiceRate(String serviceRate) {
		this.serviceRate = serviceRate;
	}

	@Transient
	public Map<Integer, LambdaRouteHop> getMainRouteHops() {
		return mainRouteHops;
	}

	public void setMainRouteHops(Map<Integer, LambdaRouteHop> mainRouteHops) {
		this.mainRouteHops = mainRouteHops;
	}

	@Transient
	public Map<Integer, LambdaRouteHop> getReverseRouteHops() {
		return reverseRouteHops;
	}

	public void setReverseRouteHops(Map<Integer, LambdaRouteHop> reverseRouteHops) {
		this.reverseRouteHops = reverseRouteHops;
	}
	
	@Transient
	public Collection<LambdaRouteHop> getLambdaHops(){
		List<LambdaRouteHop> hops = new ArrayList<LambdaRouteHop>();
		hops.addAll(mainRouteHops.values());
		hops.addAll(reverseRouteHops.values());
		hops.addAll(protectMainRouteHops.values());
		hops.addAll(protectReverseRouteHops.values());
		return hops;
	}
	
	@Transient
	public LambdaLevel getLambdaLevel() {
		return lambdaLevel;
	}

	public void setLambdaLevel(LambdaLevel lambdaLevel) {
		this.lambdaLevel = lambdaLevel;
	}
	public enum LambdaLevel{
		SERVICE,ROUTE
	}
	
	@Transient
	public Map<Integer, LambdaRouteHop> getProtectMainRouteHops() {
		return protectMainRouteHops;
	}

	public void setProtectMainRouteHops(Map<Integer, LambdaRouteHop> protectMainRouteHops) {
		this.protectMainRouteHops = protectMainRouteHops;
	}

	@Transient
	public Map<Integer, LambdaRouteHop> getProtectReverseRouteHops() {
		return protectReverseRouteHops;
	}

	public void setProtectReverseRouteHops(Map<Integer, LambdaRouteHop> protectReverseRouteHops) {
		this.protectReverseRouteHops = protectReverseRouteHops;
	}
	
	@Override
	public String toString() {
		return name;
	}
	
	public LambdaRoute copy()
	{
		LambdaRoute lambdaRoute = new LambdaRoute();
		lambdaRoute.setName(getName());
		lambdaRoute.setStartNodeId(getStartNodeId());
		lambdaRoute.setEndNodeId(getEndNodeId());
		lambdaRoute.setStartLineInterface(getStartLineInterface());
		lambdaRoute.setEndLineInterface(getEndLineInterface());
		lambdaRoute.setVersionId(getVersionId());
		lambdaRoute.setLambda(getLambda());
		lambdaRoute.setFrequency(getFrequency());
		lambdaRoute.setMode(getMode());
		lambdaRoute.setCongestionThreshold(getCongestionThreshold());
		lambdaRoute.setLambdaLevel(getLambdaLevel());
		lambdaRoute.setServiceRate(getServiceRate());
		
		if(getMainRouteHops() != null)
    		for(Integer index : getMainRouteHops().keySet())
    		{
    			LambdaRouteHop newHop = getMainRouteHops().get(index).copy();
    			lambdaRoute.getMainRouteHops().put(index, newHop);
    		}
		if(getReverseRouteHops() != null)
    		for(Integer index : getReverseRouteHops().keySet())
    		{
    			LambdaRouteHop newHop = getReverseRouteHops().get(index).copy();
    			lambdaRoute.getReverseRouteHops().put(index, newHop);
    		}
		if(getProtectMainRouteHops() != null)
    		for(Integer index : getProtectMainRouteHops().keySet())
    		{
    			LambdaRouteHop newHop = getProtectMainRouteHops().get(index).copy();
    			lambdaRoute.getProtectMainRouteHops().put(index, newHop);
    		}
		if(getProtectReverseRouteHops() != null)
    		for(Integer index : getProtectReverseRouteHops().keySet())
    		{
    			LambdaRouteHop newHop = getProtectReverseRouteHops().get(index).copy();
    			lambdaRoute.getProtectReverseRouteHops().put(index, newHop);
    		}
		return lambdaRoute;
	}
}
