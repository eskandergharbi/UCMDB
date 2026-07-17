package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.PortFlowDirection;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.PortMeduimType;

@Entity
@Table(name = "UCMDB_BOARD_TYPE_PORT_VW")
public class BoardTypePort {

	private String id;       
	private String boardTypePortId;            
    
	private NodeInterfaceType portType;
	private Integer portIndex;
	private String portFrequency;
	private String portCaption;
	private String drawingIndex;
	private String xPercentage;
	private String yPercentage;
	private String widthPercentage;
	private String heightPercentage;
    private String boardTypeId;
    private Integer channelNumber;
	protected Boolean hasFunctionnality;
	private PortFlowDirection portFlowDirection;
	private String technology;
	private PortMeduimType portMeduimType;
	private String activePortCaption;
	// Getters with annotations

	@Id
	@Column(name="ID")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}
	
	@Enumerated(EnumType.STRING)
	@Column(name = "PORT_TYPE")
	public NodeInterfaceType getPortType() {
		return portType;
	}

	public void setPortType(NodeInterfaceType portType) {
		this.portType = portType;
	}

	@Column(name = "PORT_INDEX")
	public Integer getPortIndex() {
		return portIndex;
	}

	public void setPortIndex(Integer portIndex) {
		this.portIndex = portIndex;
	}

	@Column(name = "PORT_FREQUENCY")
	public String getPortFrequency() {
		return portFrequency;
	}

	public void setPortFrequency(String portFrequency) {
		this.portFrequency = portFrequency;
	}

	@Column(name = "PORT_CAPTION")
	public String getPortCaption() {
		return portCaption;
	}

	public void setPortCaption(String portCaption) {
		this.portCaption = portCaption;
	}

	@Column(name = "DRAWING_INDEX")
	public String getDrawingIndex() {
		return drawingIndex;
	}

	public void setDrawingIndex(String drawingIndex) {
		this.drawingIndex = drawingIndex;
	}

	@Column(name = "X_PERCENTAGE")
	public String getXPercentage() {
		return xPercentage;
	}

	public void setXPercentage(String xPercentage) {
		this.xPercentage = xPercentage;
	}

	@Column(name = "Y_PERCENTAGE")
	public String getYPercentage() {
		return yPercentage;
	}

	public void setYPercentage(String yPercentage) {
		this.yPercentage = yPercentage;
	}

	@Column(name = "WIDTH_PERCENTAGE")
	public String getWidthPercentage() {
		return widthPercentage;
	}

	public void setWidthPercentage(String widthPercentage) {
		this.widthPercentage = widthPercentage;
	}

	@Column(name = "HEIGHT_PERCENTAGE")
	public String getHeightPercentage() {
		return heightPercentage;
	}

	public void setHeightPercentage(String heightPercentage) {
		this.heightPercentage = heightPercentage;
	}
	@Column(name = "BOARD_TYPE_ID",insertable =false , updatable =false)
	public String getBoardTypeId() {
		return boardTypeId;
	}
	public void setBoardTypeId(String boardTypeId) {
		this.boardTypeId = boardTypeId;
	}
	
	@Column(name = "hasFunctionnality")
	public Boolean isHasFunctionnality() {
		Boolean retVal = true;
		if(hasFunctionnality != null)
		{
			retVal = hasFunctionnality;
		}
		
		return retVal;
	}
	
	public void setHasFunctionnality(Boolean hasFunctionnality) {
		this.hasFunctionnality = hasFunctionnality;
	}
	
//	@Override
	@Transient
    public Integer getIndex() {
	    return getPortIndex();
    }
	
     @Column(name = "channelNumber")
	public Integer getChannelNumber() {
	    return channelNumber;
    }

	public void setChannelNumber(Integer channelNumber) {
	    this.channelNumber = channelNumber;
    } 
	
	@Column(name="PortFlowDirection")
	@Enumerated(EnumType.ORDINAL)
	public PortFlowDirection getPortFlowDirection() {
		return portFlowDirection;
	}

	public void setPortFlowDirection(PortFlowDirection portFlowDirection) {
		this.portFlowDirection = portFlowDirection;
	}
	@Column(name = "technology")
	public String getTechnology() {
		return technology;
	}

	public void setTechnology(String technology) {
		this.technology = technology;
	}
	@Column(name="PortMeduimType")
	@Enumerated(EnumType.ORDINAL)
	public PortMeduimType getPortMeduimType() {
		return portMeduimType;
	}

	public void setPortMeduimType(PortMeduimType portMeduimType) {
		this.portMeduimType = portMeduimType;
	}
	@Column(name="board_type_port_id")
	public String getBoardTypePortId() {
		return boardTypePortId;
	}

	public void setBoardTypePortId(String boardTypePortId) {
		this.boardTypePortId = boardTypePortId;
	}

	@Column(name = "activePortCaption")
	public String getActivePortCaption() {
		return activePortCaption;
	}
	
	public void setActivePortCaption(String activePortCaption) {
		this.activePortCaption = activePortCaption;
	}
	
}
