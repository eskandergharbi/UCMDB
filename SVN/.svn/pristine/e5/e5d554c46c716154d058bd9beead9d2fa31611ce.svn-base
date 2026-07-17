package com.nettom.ace.ucmdb.domain.model.network.pointtemplate;

import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

@Entity
@Table(name = "TEMPLATELABELCRITERIA")
@Cacheable
public class TemplateLabelCriteria extends NepObject implements Comparable<TemplateLabelCriteria> {
	
	/**
     * 
     */
	private static final long serialVersionUID = 1L;
	
	private String id;
	private String description;
	private PointElementType templateElementType;
	private String templateId;
	private int order;
	
	public TemplateLabelCriteria() {
		
	}
	
	public TemplateLabelCriteria(String description, PointElementType templateElementType) {
		super();
		this.description = description;
		this.templateElementType = templateElementType;
		
	}
	
	@Id
	@Column(name = "id", nullable = false)
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "description")
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	@Column(name = "templateElementType", length = 100)
	@Enumerated(EnumType.STRING)
	public PointElementType getTemplateElementType() {
		return templateElementType;
	}
	
	public void setTemplateElementType(PointElementType templateElementType) {
		this.templateElementType = templateElementType;
	}
	
	@Column(name = "templateid")
	@XmlIDREF
	public String getTemplateId() {
		return templateId;
	}
	
	public void setTemplateId(String templateId) {
		this.templateId = templateId;
	}
	
	@Column(name = "c_order")
	public int getOrder() {
		return order;
	}
	
	public void setOrder(int order) {
		this.order = order;
	}
	
	@Override
	public int compareTo(TemplateLabelCriteria o) {
		return getOrder() - o.getOrder();
	}
	
}

