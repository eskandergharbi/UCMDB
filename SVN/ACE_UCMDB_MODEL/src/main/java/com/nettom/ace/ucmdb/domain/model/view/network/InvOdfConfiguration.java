package com.nettom.ace.ucmdb.domain.model.view.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;

@Entity
@Table(name = "ODF_CONFIGURATION_VW")
public class InvOdfConfiguration extends InvNode {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6903559209900540066L;
 	private String category;
	private String odfCabinetName;
	private String odfMagazineName;
	private Long magazinePortNumber;
	private String odfTypeName;
	private Long columnSize;
	private Long rowIndex;
	private Long columnIndex;

	@Id
	@Column(name = "odfid")
	@Override
	public String getId() {
		// TODO Auto-generated method stub
		return super.getId();
	}

	@PropertyUI(displayName = "ID", order = 0)
	@Override
	public String getObjectId() {
		// TODO Auto-generated method stub
		return super.getObjectId();
	}

	@PropertyUI(displayName = "Name", order = 1)
	@Override
	public String getName() {
		// TODO Auto-generated method stub
		return super.getName();
	}

	@PropertyUI(displayName = "Category", order = 2)
	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	@PropertyUI(displayName = "Site ID", order = 3)
	@Column(name = "SITE_OBJECTID")
	@Override
	public String getSiteId() {
		// TODO Auto-generated method stub
		return super.getSiteId();
	}

	

	@PropertyUI(displayName = "Site Name", order = 4)
	@Column(name = "SITE_NAME")
	@Override
	public String getSiteName() {
		// TODO Auto-generated method stub
		return super.getSiteName();
	}

	@PropertyUI(displayName = "Cabinet Name", order = 5)
	@Column(name = "ODFCABINET_NAME")
	public String getOdfCabinetName() {
		return odfCabinetName;
	}

	public void setOdfCabinetName(String odfCabinetName) {
		this.odfCabinetName = odfCabinetName;
	}

	@PropertyUI(displayName = "Magazine Name", order = 6)
	@Column(name = "ODFMAGAZINE_NAME")
	public String getOdfMagazineName() {
		return odfMagazineName;
	}

	public void setOdfMagazineName(String odfMagazineName) {
		this.odfMagazineName = odfMagazineName;
	}

	@PropertyUI(displayName = "Magazine Port Number", order = 7)
	@Column(name = "MAGAZINE_PORT_NUMBER")
	public Long getMagazinePortNumber() {
		return magazinePortNumber;
	}

	public void setMagazinePortNumber(Long magazinePortNumber) {
		this.magazinePortNumber = magazinePortNumber;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "NET_STATUS_NAME")
	@Override
	public String getNetStatusName() {
		// TODO Auto-generated method stub
		return super.getNetStatusName();
	}
	@Column(name = "ODF_TYPE_NAME")
	public String getOdfTypeName() {
		return odfTypeName;
	}

	public void setOdfTypeName(String odfTypeName) {
		this.odfTypeName = odfTypeName;
	}

	public Long getColumnSize() {
		return columnSize;
	}

	public void setColumnSize(Long columnSize) {
		this.columnSize = columnSize;
	}

	public Long getRowIndex() {
		return rowIndex;
	}

	public void setRowIndex(Long rowIndex) {
		this.rowIndex = rowIndex;
	}

	public Long getColumnIndex() {
		return columnIndex;
	}

	public void setColumnIndex(Long columnIndex) {
		this.columnIndex = columnIndex;
	}

}
