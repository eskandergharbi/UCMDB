package com.nettom.ace.ucmdb.domain.model.dwdm;

import java.time.LocalDateTime;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;
import javax.persistence.Transient;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.domain.model.Followed;

@MappedSuperclass // CableType instead of Followed to be resloved later
public abstract class Cable<U extends CableToOspPathwayMapping<?>> extends Followed implements Comparable<Cable<U>> {
	

	private static final long serialVersionUID = 1L;
	private static final Log log = LogFactory.getLog(Cable.class);
	
	protected String name;
	//protected String type;
	protected Integer innerDuctIndex;// ==>innerduct
	protected LocalDateTime installDate;
	protected String operator;
	protected String workOrder;
	
	public Cable() {
		super();
	}
	
	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "NAME")
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Override
	public String toString() {
		return name;
	}
	
	@Override
	public int compareTo(Cable<U> o) {
		
		if(o != null && o.getName() != null && this.getName() != null)
		{
			return this.getName().compareTo(o.getName());
		}
		
		return 0;
	}
	
	 
  	public abstract void setVersionId(String versionId);
	@Transient
	public abstract Integer getInnerDuctIndex();
	public abstract void setInnerDuctIndex(Integer index);
	@Transient
	public abstract LocalDateTime getInstallDate();
	public abstract void setInstallDate(LocalDateTime installDate);
	@Transient
	public abstract String getWorkOrder();
	public abstract void setWorkOrder(String workOrder);
	@Transient
	public abstract String getOperator();
	public abstract void setOperator(String operator);
	@Transient
//	@XmlTransient
//	public abstract T getType();
	public abstract void setType(String type);
	
 
	
}
