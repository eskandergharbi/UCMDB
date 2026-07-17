package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "NODEINTERFACESTATUS")
public class NodeInterfaceStatus extends Followed {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private String name;
	private String description;
	private Boolean allowConnection = true;
	private Boolean allowTraffic = true;
	
	public NodeInterfaceStatus() {
		super();
	}
	
	public NodeInterfaceStatus(String id) {
		super(id);
	}
	
	public NodeInterfaceStatus(String id, LocalDateTime changedate, String changedby, LocalDateTime insertdate, String name, String description, Boolean allowConnection, Boolean allowTraffic) {
		super(id, changedate, changedby, insertdate);
		this.name = name;
		this.description = description;
		this.allowConnection = allowConnection;
		this.allowTraffic = allowTraffic;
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
	
	@Column(name = "allowConnection")
	public Boolean getAllowConnection() {
		return allowConnection;
	}
	
	public void setAllowConnection(Boolean allowConnection) {
		this.allowConnection = allowConnection;
	}
	
	@Column(name = "allowTraffic")
	public Boolean getAllowTraffic() {
		return allowTraffic;
	}
	
	public void setAllowTraffic(Boolean allowTraffic) {
		this.allowTraffic = allowTraffic;
	}

	@Override
	public String toString() {
		return name;
	}
}
