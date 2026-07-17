package com.nettom.ace.ucmdb.domain.model.dwdm;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithName;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

@Entity
@Table(name = "COAX_CABLE")
public class CoaxCable extends Cable<CoaxCableToOspPathwayMapping>
		implements IElementWithName, IElementWithAdditionalInfo {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String type;
	private String versionId;

	public CoaxCable() {
		super();
	}

	public CoaxCable(Integer innerDuctIndex) {

		super();

		this.innerDuctIndex = innerDuctIndex;

	}

	@Column(name = "COAX_CABLE_TYPE_ID")
	@XmlIDREF
	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	@Column(name = "INNERDUCTINDEX")
	public Integer getInnerDuctIndex() {
		return innerDuctIndex;
	}

	public void setInnerDuctIndex(Integer innerDuctIndex) {
		this.innerDuctIndex = innerDuctIndex;
	}

	@Column(name = "INSTALLDATE")
	public LocalDateTime getInstallDate() {
		return installDate;
	}

	public void setInstallDate(LocalDateTime installDate) {
		this.installDate = installDate;
	}

	@Column(name = "OPERATOR")
	public String getOperator() {
		return operator;
	}

	public void setOperator(String operator) {
		this.operator = operator;
	}

	@Column(name = "WORKORDER")
	public String getWorkOrder() {
		return workOrder;
	}

	public void setWorkOrder(String workOrder) {
		this.workOrder = workOrder;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Transient
	public PossibleNodeType getNodeType() {
		return PossibleNodeType.COAX_CABLE;
	}

	@Transient
	@Override
	public PointElementType getFollowedElmentType() {
		return PointElementType.COAX_CABLE;
	}

	@Override
	@XmlTransient
	@Transient
	public String getElementId() {
		return getId();
	}

	@Transient
	@Override
	public String getElementName() {
		return getName();
	}

}
