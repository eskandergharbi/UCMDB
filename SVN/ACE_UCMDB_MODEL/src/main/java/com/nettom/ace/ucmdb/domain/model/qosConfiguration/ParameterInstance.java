package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import java.time.LocalDateTime;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;

@Entity
@Table(name = "PARAMETER_INSTANCE")
public class ParameterInstance extends NepObject implements java.io.Serializable {

	// Fields
	private static final long serialVersionUID = 1669865741981133231L;

	private String parameter;
	private String commandInstance;
	private String parameterValue;
	private String insertedBy;
	private LocalDateTime insertDate;
	private String updatedBy;
	private LocalDateTime updateDate;

	// Constructors

	/** default constructor */
	public ParameterInstance() {
	}

	/** minimal constructor */
	public ParameterInstance(String id) {
		this.id = id;
	}

	/** full constructor */
	public ParameterInstance(String id, String parameter, String commandInstance, String parameterValue) {
		this.id = id;
		this.parameter = parameter;
		this.commandInstance = commandInstance;
		this.parameterValue = parameterValue;
	}

	// Property accessors
	@Id
	@Column(name = "ID", unique = true, nullable = false, length = 50)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "PARAMETER_ID")
	@XmlIDREF
	public String getParameter() {
		return this.parameter;
	}

	public void setParameter(String parameter) {
		this.parameter = parameter;
	}

	@Column(name = "COMMAND_INSTANCE_ID")
	@XmlIDREF
	public String getCommandInstance() {
		return this.commandInstance;
	}

	public void setCommandInstance(String commandInstance) {
		this.commandInstance = commandInstance;
	}

	@Column(name = "PARAMETER_VALUE", length = 1000)
	public String getParameterValue() {
		return this.parameterValue;
	}

	public void setParameterValue(String parameterValue) {
		this.parameterValue = parameterValue;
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
	public LocalDateTime getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(LocalDateTime updateDate) {
		this.updateDate = updateDate;
	}

	@Transient
	public Boolean getBooleanValue() {
		Boolean res = NptUtils.parseBoolean(parameterValue);
		if (res != null)
			return res;
		return false;
	}

	@Transient
	public Integer getIntegerValue() {
		Integer res = NptUtils.parseInt(parameterValue);
		if (res != null)
			return res;
		return 0;
	}

	@Transient
	public List<String> getListOfValues() {
		return NptUtils.convertStringToList(parameterValue, QosConfigurationEnums.SPLIT_SEPERATOR);
	}

	@Transient
	public String getStringValue() {
		return parameterValue;
	}

	@Transient
	public void setValue(Boolean value) {
		String persistedValue = null;
		if (value != null)
			persistedValue = value.toString();
		parameterValue = persistedValue;
	}

	@Transient
	public void setValue(Integer value) {
		String persistedValue = null;
		if (value != null)
			persistedValue = value.toString();
		parameterValue = persistedValue;
	}

	@Transient
	public void setValue(List<String> values) {
		String persistedValue = null;
		if (values != null && values.size() > 0)
			persistedValue = NptUtils.convertListToString(values, QosConfigurationEnums.SPLIT_SEPERATOR);
		parameterValue = persistedValue;
	}
	@Transient
	public Parameter getParameterOb() {
		Parameter parameterInstance = new Parameter();
		parameterInstance.setId(parameter);
		return parameterInstance;
		
	}
	@Transient
	public String getFormattedValue() {
		StringBuffer formattedValue = new StringBuffer();
		appendFormattedValue(formattedValue,getParameterOb());
		return formattedValue.toString();
	}
	
	@Transient
	public void appendFormattedValue(StringBuffer formattedValue,Parameter parameter) {
		//String formattedValue = "";
		if(parameterValue != null && parameter != null && parameter.getDisplayName() != null && parameter.getParameterType() != null)
		{
			formattedValue.append(parameter.getDisplayName()).append(QosConfigurationEnums.DISPLAY_SPACE);
			switch (parameter.getParameterType())
			{
				case stringCollection:
					formattedValue.append(parameterValue.replaceAll(QosConfigurationEnums.SPLIT_SEPERATOR, QosConfigurationEnums.DISPLAY_SEPERATOR));
					break;
				case bool:
					if(getBooleanValue())
					{
						formattedValue.append(parameter.getDisplayName());
					}
					break;
				default:
					formattedValue.append(parameterValue);
					break;
			}
		}
		//return formattedValue;
	}
 
	public ParameterInstanceDto toParameterInstanceDto() {
        ParameterInstanceDto dto = new ParameterInstanceDto();
        dto.setId(getId());
        dto.setParameterId(getParameter());
        dto.setCommandInstance(getCommandInstance());
        dto.setParameterValue(getParameterValue());
        dto.setInsertedBy(getInsertedBy());
        dto.setInsertDate(getInsertDate());
        dto.setUpdatedBy(getUpdatedBy());
        dto.setUpdateDate(getUpdateDate());
        return dto;
    }
}