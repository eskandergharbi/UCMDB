package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.BoardLogicalRole;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.PortFlowDirection;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNepObject;

@Entity
@Table(name = "UCMDB_BOARD_TYPE_VW")
public class InvBoardType extends InvNepObject {

	private static final long serialVersionUID = -4293095382997995700L;

	private String boardTypeId;
	private String boardTypeCode;
	private int portIndex;
	private PortFlowDirection portFlowDirection;
	private String dType;

	@Id
	@Override
	@Column(name = "BOARD_TYPE_ID")
	public String getId() {
		return super.getId();
	}

	@Column(name = "board_type_id")
	public String getBoardTypeId() {
		return boardTypeId;
	}

	public void setBoardTypeId(String boardTypeId) {
		this.boardTypeId = boardTypeId;
	}

	@Column(name = "board_type_code")
	public String getBoardTypeCode() {
		return boardTypeCode;
	}

	public void setBoardTypeCode(String boardTypeCode) {
		this.boardTypeCode = boardTypeCode;
	}

//	@Column(name = "port_index")
//	public int getPortIndex() {
//		return portIndex;
//	}

	public void setPortIndex(int portIndex) {
		this.portIndex = portIndex;
	}

//	@Column(name = "portFlowDirection")
//	@Enumerated(EnumType.ORDINAL)
//	public PortFlowDirection getPortFlowDirection() {
//		return portFlowDirection;
//	}
//
//	public void setPortFlowDirection(PortFlowDirection portFlowDirection) {
//		this.portFlowDirection = portFlowDirection;
//	}

	@Column(name = "DTYPE")
	public String getdType() {
		return dType;
	}

	public void setdType(String dType) {
		this.dType = dType;
	}

	@Transient
	public BoardLogicalRole getLogicalRole() {

		return BoardLogicalRole.UNSPECIFIED;
	}

	@Transient
	public boolean isTransponder() {
		if ("TransponderBoardType".equals(getdType()) || getLogicalRole() == BoardLogicalRole.TRANSPONDER)
			return true;
		return false;
	}

	@Transient
	public boolean isTributary() {

		return "TributaryBoardType".equals(getdType());
	}

	@Transient
	public boolean isLine() {
		if ("LineBoardType".equals(getdType()) || getLogicalRole() == BoardLogicalRole.Line)
			return true;
		return false;
	}
}
