package com.nettom.ace.ucmdb.domain.model.network.mdf;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.ddf.Magazine.MagazineType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;

@Entity
@Table(name = "UCMDB_MDFMAGAZINE_VW")
public class InvMdfMagazine extends Followed{

	/**
	 * 
	 */
	private static final long serialVersionUID = -2973406899853158421L;
	
	private String name = "New Magazine";
	private MagazineType magazineType = MagazineType.Vertical;
	private NodeInterfaceType portType = NodeInterfaceType.ADSL;
	private int startRowIndex = 1;
	private int startColumnIndex = 1;
	private int rowSize;
	private int columnSize;
	private String subscriber;
	private String impedance;
	private String cabinet;
	private String nodeId;
	private String cabinetName;
	
	/** default constructor */
	public InvMdfMagazine() {
	}
	
	/** minimal constructor */
	public InvMdfMagazine(String id) {
		this.id = id;
	}
	
	// Property accessors
	@Id
	@Column(name = "MAGAZINEID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@PropertyUI(displayName = "Name", order = 0)
	@Column(name = "NAME")
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@PropertyUI(displayName = "Magazine Type", order = 1)
	@Column(name = "MAGAZINETYPE")
	@Enumerated(EnumType.STRING)
	public MagazineType getMagazineType() {
		return magazineType;
	}
	
	public void setMagazineType(MagazineType magazineType) {
		this.magazineType = magazineType;
	}
	
	@PropertyUI(displayName = "Port Type", order = 2)
	@Column(name = "PORTTYPE")
	@Enumerated(EnumType.STRING)
	public NodeInterfaceType getPortType() {
		return portType;
	}
	
	public void setPortType(NodeInterfaceType portType) {
		this.portType = portType;
	}
	
	@PropertyUI(displayName = "Start Row Index", order = 3)
	@Column(name = "STARTROWINDEX")
	public int getStartRowIndex() {
		return startRowIndex;
	}
	
	public void setStartRowIndex(int startRowIndex) {
		this.startRowIndex = startRowIndex;
	}
	
	@PropertyUI(displayName = "Start Column Index", order = 4)
	@Column(name = "STARTCOLUMNINDEX")
	public int getStartColumnIndex() {
		return startColumnIndex;
	}
	
	public void setStartColumnIndex(int startColumnIndex) {
		this.startColumnIndex = startColumnIndex;
	}
	
	@PropertyUI(displayName = "Row Size", order = 5)
	@Column(name = "ROWSIZE")
	public int getRowSize() {
		return rowSize;
	}
	
	public void setRowSize(int rowSize) {
		this.rowSize = rowSize;
	}
	
	@PropertyUI(displayName = "Column Size", order = 6)
	@Column(name = "COLUMNSIZE")
	public int getColumnSize() {
		return columnSize;
	}
	
	public void setColumnSize(int columnSize) {
		this.columnSize = columnSize;
	}
	
	
	@Column(name = "CABINETID", updatable = true, insertable = true)
	@XmlTransient
	public String getCabinet() {
		return cabinet;
	}
	
	public void setCabinet(String cabinet) {
		this.cabinet = cabinet;
	}
	
	
	public String toString() {
		return getName();
	}
	
	@PropertyUI(displayName = "Subscriber", order = 8)
	@Column(name = "SUBSCRIBER")
	public String getSubscriber() {
		return this.subscriber;
	}

	public void setSubscriber(String subscriber) {
		this.subscriber = subscriber;
	}

	@PropertyUI(displayName = "Impedance", order = 9)
	@Column(name = "IMPEDANCE")
	public String getImpedance() {
		return this.impedance;
	}

	public void setImpedance(String impedance) {
		this.impedance = impedance;
	}

	@Column(name = "NODEID")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@PropertyUI(displayName = "Cabinet", order = 7)
	@Column(name = "CABINET_NAME")
	public String getCabinetName() {
		return cabinetName;
	}

	public void setCabinetName(String cabinetName) {
		this.cabinetName = cabinetName;
	}
	
	@Transient
	public MdfCabinet getMdfCabinet() {
		
		if(getCabinet()==null)
			return null ;
		
		MdfCabinet mdfCabinet = new MdfCabinet();
		mdfCabinet.setId(getCabinet());
		mdfCabinet.setName(getCabinetName());
		return mdfCabinet;
	}

	public void setMdfCabinet(MdfCabinet mdfCabinet) {
		if (mdfCabinet != null) {
			setCabinet(mdfCabinet.getId());
			setCabinetName(mdfCabinet.getName());
		}
	}
}
