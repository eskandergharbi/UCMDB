package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
@Table(name="ROLE")
public class Role extends NepObject {
    private String roleName;
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public Role() {
		super();
	}

	public Role(String id) {
		super(id);
	}
	@Id
	@Column(name = "ROLE_ID", nullable = false)
	@XmlTransient
	@Override
	public String getId() {
		return this.id;
	}
	
    @Override
	public void setId(String id) {
		this.id = id;
	}
    @Column(name="ROLE_NAME")
	public String getRoleName() {
		return roleName;
	}

	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}

	@Override
	public String toString() {
		return  roleName ;
	}
	
}
