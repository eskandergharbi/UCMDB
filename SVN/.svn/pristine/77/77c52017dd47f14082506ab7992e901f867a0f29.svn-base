package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import java.time.LocalDateTime;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationEnums.ParameterType;

@Entity
@Table(name = "PARAMETER")
public class Parameter extends NepObject implements java.io.Serializable {

	// Fields

	private static final long serialVersionUID = 5284228734990994285L;
	private String command;
	private String displayName;
	private ParameterType parameterType;
	private String possibleValues;
	private Integer paramterIndex = 0;
	private Integer maxValue;
	private Integer minValue;
	private String insertedBy;
	private LocalDateTime insertDate;
	private String updatedBy;
	private Date updateDate;
	private String descriptor;

	// Constructors

	/** default constructor */
	public Parameter() {
	}

	/** minimal constructor */
	public Parameter(String displayName) {
		this.displayName = displayName;
	}

	/** full constructor */
	public Parameter(String id, String command, String displayName) {
		this.id = id;
		this.command = command;
		this.displayName = displayName;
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

	@Column(name = "COMMAND_ID")
	@XmlTransient
	public String getCommand() {
		return this.command;
	}

	public void setCommand(String command) {
		this.command = command;
	}

	@Column(name = "DISPLAY_NAME", length = 100)
	public String getDisplayName() {
		return this.displayName;
	}

	@Transient
	public String getShortName() {
		if (displayName != null && !displayName.isEmpty())
			return displayName.toLowerCase().trim().replaceAll(" ", "");
		return "";
	}

	public void setDisplayName(String displayName) {
		this.displayName = displayName;
	}

	@Enumerated(EnumType.STRING)
	@Column(name = "PARAMETER_TYPE", length = 100)
	public ParameterType getParameterType() {
		return this.parameterType;
	}

	public void setParameterType(ParameterType parameterType) {
		this.parameterType = parameterType;
	}

	@Column(name = "POSSIBLE_VALUES", length = 1000)
	public String getPossibleValues() {
		return this.possibleValues;
	}

	public void setPossibleValues(String possibleValues) {
		this.possibleValues = possibleValues;
	}

	@Column(name = "MAX_VALUE")
	public Integer getMaxValue() {
		return maxValue;
	}

	public void setMaxValue(Integer maxValue) {
		this.maxValue = maxValue;
	}

	@Column(name = "MIN_VALUE")
	public Integer getMinValue() {
		return minValue;
	}

	public void setMinValue(Integer minValue) {
		this.minValue = minValue;
	}

	@Column(name = "PARAMTER_INDEX", precision = 8, scale = 0)
	public Integer getParamterIndex() {
		return this.paramterIndex;
	}

	public void setParamterIndex(Integer paramterIndex) {
		this.paramterIndex = paramterIndex;
	}

	@Column(name = "INSERTEDBY")
	public String getInsertedBy() {
		return insertedBy;
	}

	public void setInsertedBy(String insertedBy) {
		this.insertedBy = insertedBy;
	}

	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertDate() {
		return insertDate;
	}

	public void setInsertDate(LocalDateTime insertDate) {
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

	@Column(name = "DESCRIPTOR")
	@Lob
	public String getDescriptor() {
		return descriptor;
	}

	public void setDescriptor(String descriptor) {
		this.descriptor = descriptor;
	}

	public String toString() {
		if (displayName != null)
			return displayName;
		return "";
	}
}