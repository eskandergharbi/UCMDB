package com.nettom.ace.ucmdb.domain.model;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "NEPSTATUS")
public class NetStatus extends NepObject {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private String name;
	private String description;
	
	public NetStatus() {
		
	}
	
	/**
	 * mini constructor with id only
	 * 
	 * @param id
	 */
	public NetStatus(String id) {
		this.id = id;
	}
	
	// create identical copy (also same ID)
	public NetStatus(NetStatus nepStatus) {
		this.id = nepStatus.getId();
		this.name = nepStatus.getName();
		this.description = nepStatus.getDescription();
	}

	@Id
	@Column(name = "id", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "name")
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "description")
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	public String toString() {
		return name;
	}
	
	/**
	 * Use only to copy data as native(String,Boolean ...) because it doesn't need a server instance
	 * @param newNepStatus
	 */
	public void copy(NetStatus newNepStatus) {
		this.name = newNepStatus.getName();
		this.description = newNepStatus.getDescription();
	}
	
	public static Map<String,NetStatus> getNetStatusByName(Collection<NetStatus> status) {
		if(status != null)
			return status.stream().collect(Collectors.toMap(NetStatus::getName, Function.identity()));
		return new HashMap<>();
	}

	public static Map<String,NetStatus> getNetStatusByUpperName(Collection<NetStatus> NetStatuss){
		Map<String,NetStatus> res =new HashMap<String,NetStatus>();
		if(NetStatuss!=null){
			for (NetStatus netStatus : NetStatuss) {
				if(netStatus.getName()!=null)
				res.put(netStatus.getName().toUpperCase(), netStatus);
			}
		}
		return res;
	}
}
