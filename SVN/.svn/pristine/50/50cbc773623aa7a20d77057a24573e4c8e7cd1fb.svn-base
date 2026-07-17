package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import java.util.HashMap;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.model.common.PersistentEntity;

@Entity
@Table(name = "nodeinterfacetype")
public class NodeInterfaceTypeData implements PersistentEntity<NodeInterfaceType>, java.io.Serializable,Cloneable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private NodeInterfaceType portType;
	private NodeInterfaceType oduType;
	private Float capacity;//in Gbps
	private String description;
	
	public NodeInterfaceTypeData() {
	}
	
	/** full constructor */
	public NodeInterfaceTypeData(NodeInterfaceType portType, NodeInterfaceType oduType, float capacity, String description) {
		this.description = description;
		this.portType = portType;
		this.oduType = oduType;
		this.capacity = capacity;
	}
	
	@Id
	@Column(name = "portType")
	public NodeInterfaceType getPortType() {
		return this.portType;
	}
	
	@Override
	@Transient
	public NodeInterfaceType getId() {
		return getPortType();
	}
	
	
	
	public void setPortType(NodeInterfaceType portType) {
		this.portType = portType;
	}
	
	@Column(name = "oduType")
	public NodeInterfaceType getOduType() {
		return this.oduType;
	}
	
	public void setOduType(NodeInterfaceType oduType) {
		this.oduType = oduType;
	}
	
	@Column(name = "capacity")
	public Float getCapacity() {
		return capacity;
	}
	
	public void setCapacity(Float capacity) {
		this.capacity = capacity;
	}
	
	@Column(name = "description", length = 1000)
	public String getDescription() {
		return this.description;
	}
	
	@Transient
	public Map<NodeInterfaceType, Integer> getMapDescription() {
		Map<NodeInterfaceType, Integer> mapDescription = new HashMap<NodeInterfaceType, Integer>();
		if(this.description != null)
		{
			if(description.contains(";"))
			{
				for (String str : description.split(";"))
				{
					try
					{
						String[] s = str.split("_");
						mapDescription.put(NodeInterfaceType.valueOfNodeInterface(s[0]), Integer.valueOf(s[1]));
					}
					catch(Exception e)
					{
						System.out.println("Invalid description for " + portType);
					}
				}
			}
			else if(description.contains("_"))
			{
				try
				{
					String[] s = description.split("_");
					mapDescription.put(NodeInterfaceType.valueOfNodeInterface(s[0]), Integer.valueOf(s[1]));
				}
				catch(Exception e)
				{
					System.out.println("Invalid description for " + portType);
				}
			}
		}
		return mapDescription;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	public Object clone() {

		try {
			return super.clone();
		} catch (CloneNotSupportedException e) {
			return null;
		}
	}
}
