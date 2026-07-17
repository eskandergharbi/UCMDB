package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.DiscriminatorType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
@Table(name = "QOS_CONFIGURATION_ITEM")
@DiscriminatorColumn(name = "CONFIGURATION_KIND", discriminatorType = DiscriminatorType.STRING)
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
//@XmlSeeAlso({ CiscoClassMap.class, CiscoPolicyMap.class,
// CiscoPolicyConfiguration.class,CiscoInterfacePolicyMap.class,QosScript.class,NEConfigurationItem.class})
public class QosConfigurationItem extends NepObject implements java.io.Serializable {

	// Fields
	private static final long serialVersionUID = 2040049088833415444L;
	public static final String CONF_KIND_CISCO_CLASSMAP = "CiscoClassMap";
	public static final String CONF_KIND_CISCO_PlOLICYMAP = "CiscoPolicyMap";
	public static final String CONF_KIND_CISCO_PLOLICYCONFIGURATION = "CiscoPolicyConfiguration";
	public static final String CONF_KIND_CISCO_INTERFACEPOLICYMAP = "CiscoInterfacePolicyMap";
	public static final String CONF_SCRIPT = "QOS_SCRIPT";
	public static final String CONF_NE_CONFIG = "NEConfiguration";
	public static final String CONF_KIND_HUAWEI_CLASSIFIER = "HuaweiClassifier";
	protected String name;
	protected String description;
	protected String interfaceId;
	protected String neId;
	protected String nepType;
	protected String versionId;
	protected String insertedBy;
	protected Date insertDate;
	protected String updatedBy;
	protected Date updateDate;

	// Constructors

	/** default constructor */
	public QosConfigurationItem() {
	}

	/** minimal constructor */
	public QosConfigurationItem(String id) {
		this.id = id;
	}

	/** full constructor */
	public QosConfigurationItem(String id, String name, String description, String interfaceId, String neId,
			String nepType, String versionId) {
		this.id = id;
		this.name = name;
		this.description = description;
		this.interfaceId = interfaceId;
		this.neId = neId;
		this.nepType = nepType;
		this.versionId = versionId;
	}

	// Property accessors
	@Id
	@Column(name = "ID", unique = true, nullable = false, length = 100)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "NAME", length = 100)
	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "DESCRIPTION", length = 500)
	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Column(name = "INTERFACE_ID", length = 100)
	public String getInterfaceId() {
		return this.interfaceId;
	}

	public void setInterfaceId(String interfaceId) {
		this.interfaceId = interfaceId;
	}

	@Column(name = "NE_ID", length = 100)
	public String getNeId() {
		return this.neId;
	}

	public void setNeId(String neId) {
		this.neId = neId;
	}

	@Column(name = "NEP_TYPE", length = 100)
	public String getNepType() {
		return this.nepType;
	}

	public void setNepType(String nepType) {
		this.nepType = nepType;
	}

	@Column(name = "VERSIONID", length = 100)
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "INSERTEDBY")
	public String getInsertedBy() {
		return insertedBy;
	}

	public void setInsertedBy(String insertedBy) {
		this.insertedBy = insertedBy;
	}

	@Column(name = "INSERTDATE")
	public Date getInsertDate() {
		return insertDate;
	}

	public void setInsertDate(Date insertDate) {
		this.insertDate = insertDate;
	}

	@Column(name = "CHANGEDBY")
	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	@Column(name = "CHANGEDATE")
	public Date getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(Date updateDate) {
		this.updateDate = updateDate;
	}

	public String toString() {
		if (name != null)
			return name;
		return "";
	}

	@Transient
	public String getConfigurationKind() {
		return "QosConfigurationItem";
	}

}