package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import java.time.LocalDateTime;

public class ParameterInstanceDto {
	
	private String id;
    private String parameterId;             
    private String parameterDisplayName;  
    private String commandInstance;
    private String parameterValue;
    private String insertedBy;
    private LocalDateTime insertDate;
    private String updatedBy;
    private LocalDateTime updateDate;

    public ParameterInstanceDto() {}

 
    public ParameterInstanceDto(ParameterInstance pi, Parameter parameter) {
        this.id = pi.getId();
        this.parameterId = parameter != null ? parameter.getId() : null;
        this.parameterDisplayName = parameter != null ? parameter.getDisplayName() : null;
        this.commandInstance = pi.getCommandInstance();
        this.parameterValue = pi.getParameterValue();
        this.insertedBy = pi.getInsertedBy();
        this.insertDate = pi.getInsertDate();
        this.updatedBy = pi.getUpdatedBy();
        this.updateDate = pi.getUpdateDate();
    }

    public ParameterInstanceDto(ParameterInstance pi, CommandInstance commandInstance, Parameter parameter) {
        this.id = pi.getId();
        this.parameterId = parameter != null ? parameter.getId() : null;
        this.parameterDisplayName = parameter != null ? parameter.getDisplayName() : null;
        this.commandInstance = commandInstance != null ? commandInstance.getId() : pi.getCommandInstance();
        this.parameterValue = pi.getParameterValue();
        this.insertedBy = pi.getInsertedBy();
        this.insertDate = pi.getInsertDate();
        this.updatedBy = pi.getUpdatedBy();
        this.updateDate = pi.getUpdateDate();
    }
    
    public ParameterInstanceDto(ParameterInstance pi, Command command, Parameter parameter) {
        this.id = pi.getId();
        this.parameterId = parameter != null ? parameter.getId() : null;
        this.parameterDisplayName = parameter != null ? parameter.getDisplayName() : null;
        this.commandInstance = command != null ? command.getId() : pi.getCommandInstance();
        this.parameterValue = pi.getParameterValue();
        this.insertedBy = pi.getInsertedBy();
        this.insertDate = pi.getInsertDate();
        this.updatedBy = pi.getUpdatedBy();
        this.updateDate = pi.getUpdateDate();
    }

    // --- Getters & Setters ---
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getParameterId() {
        return parameterId;
    }

    public void setParameterId(String parameterId) {
        this.parameterId = parameterId;
    }

    public String getParameterDisplayName() {
        return parameterDisplayName;
    }

    public void setParameterDisplayName(String parameterDisplayName) {
        this.parameterDisplayName = parameterDisplayName;
    }

    public String getCommandInstance() {
        return commandInstance;
    }

    public void setCommandInstance(String commandInstance) {
        this.commandInstance = commandInstance;
    }

    public String getParameterValue() {
        return parameterValue;
    }

    public void setParameterValue(String parameterValue) {
        this.parameterValue = parameterValue;
    }

    public String getInsertedBy() {
        return insertedBy;
    }

    public void setInsertedBy(String insertedBy) {
        this.insertedBy = insertedBy;
    }

    public LocalDateTime getInsertDate() {
        return insertDate;
    }

    public void setInsertDate(LocalDateTime insertDate) {
        this.insertDate = insertDate;
    }

    public String getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
    }

    public LocalDateTime getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(LocalDateTime updateDate) {
        this.updateDate = updateDate;
    }

  
    public ParameterInstance toParameterInstance() {
        ParameterInstance instance = new ParameterInstance();
        instance.setId(getId());
        instance.setParameter(getParameterId());
        instance.setCommandInstance(getCommandInstance());
        instance.setParameterValue(getParameterValue());
        instance.setInsertedBy(getInsertedBy());
        instance.setInsertDate(getInsertDate());
        instance.setUpdatedBy(getUpdatedBy());
        instance.setUpdateDate(getUpdateDate());
        return instance;
    }
}
