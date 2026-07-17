package com.nettom.ace.ucmdb.domain.model.anpo;



import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;

import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterConnector;

import java.io.Serializable;
import java.util.Collections;
import java.util.LinkedList;

@XmlAccessorType(XmlAccessType.PROPERTY)
public class Path implements Serializable {
	
	/** serialVersionUID */
    private static final long serialVersionUID = 1L;

	private LinkedList<Hop> hops = new LinkedList<Hop>();
	
	private String routeName = "";
	private String allocPool;
	private String routeSpec;
	private String routeType; // cs or ps
	private String transmissionMode;
	private String operator;
	private String destination;
	protected ImporterConnector importerConnector;	
	private String trafficType;// UserDemandsTrafficTypes to be used in NodeB Server csv Handler
	private Integer vlan;

	@Transient
	public ImporterConnector getImporterConnector() {
		return importerConnector;
	}
	
	public void setImporterConnector(ImporterConnector importerConnector) {
		this.importerConnector = importerConnector;
	} 

	
	public Path() {
		super();
	}
	
	@XmlElement(name = "hop")
	public LinkedList<Hop> getHops() {
		return hops;
	}
	
	public void setHops(LinkedList<Hop> hops) {
		this.hops = hops;
	}
	
	public String getAllocPool() {
		return allocPool;
	}
	
	public void setAllocPool(String allocPool) {
		this.allocPool = allocPool;
	}
	
	public String getRouteSpec() {
		return routeSpec;
	}
	
	public void setRouteSpec(String routeSpec) {
		this.routeSpec = routeSpec;
	}
	
	public String getRouteType() {
		return routeType;
	}
	
	public void setRouteType(String routeType) {
		this.routeType = routeType;
	}
	
	public String getRouteName() {
		return routeName;
	}
	
	public void setRouteName(String routeName) {
		this.routeName = routeName;
	}
	
	public String getTransmissionMode() {
		return transmissionMode;
	}
	
	public void setTransmissionMode(String transmissionMode) {
		this.transmissionMode = transmissionMode;
	}
	
	public boolean equals(Object obj) {
		if(this == obj)
			return true;
		if(obj == null)
			return false;
		if(getClass() != obj.getClass())
			return false;
		Path other = (Path) obj;
		if(hops == null)
		{
			if(other.hops != null)
				return false;
		}
		else if(!hops.equals(other.hops))
			return false;
		return true;
	}
	
	public int hashCode() {
		return hops.hashCode();
	}
	
	public String toString() {
		
		StringBuffer sb = new StringBuffer();
		
		for (Hop hop : hops)
		{
			sb.append(hop.toString());
			sb.append("\n");
		}
		
		return sb.toString();
	}

	public String getTrafficType() {
	    return trafficType;
    }

	public void setTrafficType(String trafficType) {
	    this.trafficType = trafficType;
    }

	public void reverse(){
		
		Collections.reverse(hops);
		
		for (Hop hop : hops)
			hop.reverse();
	}
	
	public String getOperator() {
		return operator;
	}

	public void setOperator(String operator) {
		this.operator = operator;
	}
	
	public Path copy() {
		
		Path route = new Path();
		route.setRouteName(routeName);
		route.setImporterConnector(importerConnector);
		route.setAllocPool(allocPool);
		route.setRouteSpec(routeSpec);
		route.setRouteType(routeType);
		route.setTrafficType(trafficType);
		route.setTransmissionMode(transmissionMode);
		route.setOperator(operator);
		
		LinkedList<Hop> newHops = new LinkedList<Hop>();
		for (Hop hop : getHops())
			newHops.add(hop.copy());
		
		route.setHops(newHops);
		
		return route;
	}
	
	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

	public Integer getVlan() {
	    return vlan;
    }

	public void setVlan(Integer vlan) {
	    this.vlan = vlan;
    }
	
	public String deduceTrafficType() {
		
		String trafficType = TransmissionMode.E1.toString();
		
		if(getTransmissionMode() != null)
			trafficType = getTransmissionMode().toString();
		
		else if(((SpecificPath) this).getTrafficType() != null)
		{
			try
			{
				TransmissionMode mode = TransmissionMode.valueOf(((SpecificPath) this).getTrafficType());
				
				if(mode == TransmissionMode.STM1 || mode == TransmissionMode.STM4 || mode == TransmissionMode.STM16 || mode == TransmissionMode.STM64 || mode == TransmissionMode.STM256)
					trafficType = TransmissionMode.STM1.toString();
				
			}
			catch(Exception e)
			{
			}
		}
		return trafficType;
	}
}
