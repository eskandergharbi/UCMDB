package com.nettom.ace.ucmdb.domain.model.view.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.odf.OdfCabinet;
import com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine.ConnectorType;
import com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine.MagazineType;

@Entity
@Table(name = "FIBER_DISTRIBUTION_FRAME_MAGAZINE_VW")
public class InvFiberDistributionFrameMagazine extends InvNode{

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 8581723899465010609L;
	
	private String name = "New Magazine";
	private MagazineType magazineType = MagazineType.Vertical;
	private NodeInterfaceType portType = NodeInterfaceType.E1;
	private ConnectorType connectorType = ConnectorType.LCPC;
	private int startRowIndex = 1;
	private int startColumnIndex = 1;
	private int rowSize;
	private int columnSize;
	
	private String cabinetId;
	private String odfCabinetName;
	private String odfObjectId;
	private String odfId;

	@Id
	@Override
	@Column(name = "magazineid")
	public String getId() {
		// TODO Auto-generated method stub
		return super.getId();
	}
	
	@PropertyUI(displayName = "Magazine Name", order = 0)
	@Column(name = "NAME")
	public String getName() {
		return name;
	}

	@PropertyUI(displayName = "Cabinet Name", order = 1)
	@Column(name = "ODF_CABINET_NAME")
	public String getOdfCabinetName() {
		return odfCabinetName;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@PropertyUI(displayName = "Fiber Distribution Frame Id", order = 2)
	@Column(name = "ODF_OBJECTID")
	public String getOdfObjectId() {
		return odfObjectId;
	}

	@PropertyUI(displayName = "Magazine Type", order = 3)
	@Enumerated(EnumType.STRING)
	@Column(name = "MAGAZINETYPE")
	public MagazineType getMagazineType() {
		return magazineType;
	}
	
	@PropertyUI(displayName = "Start Row", order = 4)
	@Column(name = "STARTROWINDEX")
	public int getStartRowIndex() {
		return startRowIndex;
	}
	
	@PropertyUI(displayName = "Start Column", order = 5)
	@Column(name = "STARTCOLUMNINDEX")
	public int getStartColumnIndex() {
		return startColumnIndex;
	}
	
	@PropertyUI(displayName = "Rows Size", order = 6)
	@Column(name = "ROWSIZE")
	public int getRowSize() {
		return rowSize;
	}
	
	@PropertyUI(displayName = "Columns Size", order = 7)
	@Column(name = "COLUMNSIZE")
	public int getColumnSize() {
		return columnSize;
	}

	public void setColumnSize(int columnSize) {
		this.columnSize = columnSize;
	}

	@Enumerated(EnumType.STRING)
	@Column(name = "CONNECTORTYPE")
	public ConnectorType getConnectorType() {
		return connectorType;
	}

	public void setConnectorType(ConnectorType connectorType) {
		this.connectorType = connectorType;
	}


	public void setMagazineType(MagazineType magazineType) {
		this.magazineType = magazineType;
	}

	@Enumerated(EnumType.STRING)
	@Column(name = "PORTTYPE")
	public NodeInterfaceType getPortType() {
		return portType;
	}

	public void setPortType(NodeInterfaceType portType) {
		this.portType = portType;
	}

	public void setRowSize(int rowSize) {
		this.rowSize = rowSize;
	}

	public void setStartColumnIndex(int startColumnIndex) {
		this.startColumnIndex = startColumnIndex;
	}

	public void setStartRowIndex(int startRowIndex) {
		this.startRowIndex = startRowIndex;
	}

	@Column(name = "CABINETID")
	public String getCabinetId() {
		return cabinetId;
	}

	public void setCabinetId(String cabinetId) {
		this.cabinetId = cabinetId;
	}


	public void setOdfCabinetName(String odfCabinetName) {
		this.odfCabinetName = odfCabinetName;
	}

	public void setOdfObjectId(String odfObjectId) {
		this.odfObjectId = odfObjectId;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "ODFID")
	public String getOdfId() {
		return odfId;
	}

	public void setOdfId(String odfId) {
		this.odfId = odfId;
	}
	
	@Transient
	public OdfCabinet getOdfCabinet() {
		
		if(getCabinetId()==null)
			return null ;
		
		OdfCabinet odfCabinet = new OdfCabinet();
		odfCabinet.setId(getCabinetId());
		odfCabinet.setName(getOdfCabinetName());
		return odfCabinet;
	}

	public void setOdfCabinet(OdfCabinet odfCabinet) {
		if (odfCabinet != null) {
			setCabinetId(odfCabinet.getId());
			setOdfCabinetName(odfCabinet.getName());
		}
	}
}
