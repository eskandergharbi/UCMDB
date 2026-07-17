package com.nettom.ace.ucmdb.domain.model.physicalconfiguration;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance.INodeShelf;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeShelf;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;

public class ShelfBean extends ShelfAndCartRidgeShelfCommonBean<NodeShelf>
		implements INodeShelf, Serializable, Cloneable {

	private static final long serialVersionUID = 1L;

	private NodeShelf shelfView;
	private NodeCabinet cabinet;

	public static enum PossibleShelfTypes {

		Sub_Rack(0), PDU(1), COSH(2), Flex(3), Flex19(4), Flex23(5), FlexETSI(6), Universal_IFU(7), BBU(8), BBU3900(9),
		SLPU(10), PMU(11), RFU(12), BGSN(13), BUSN(14), BCTC(15), BPSN(16), FAN_Subrack(17),
		Power_Distribution_subrack(18), Dummy_Layer(19), RBCTC(20), OSN8800T32(21), OSN8800T64(22), BTS8Subrack(23),
		Monitor(24), FSMD(25), FSME(26), UNKNOWN_Shelf(27), OADM(28), OSN8800T16(29), OSN6800(30);

		@SuppressWarnings("unused")
		private int value;

		PossibleShelfTypes(int value) {
			this.value = value;
		}

		public String toString() {
			switch (this) {
			case Sub_Rack:
				return "Sub_Rack";
			case PDU:
				return "PDU";
			case COSH:
				return "Central Office Shelf (COSH)";
			case Flex:
				return "Flex Shelf";
			case Flex19:
				return "FLEX19";
			case Flex23:
				return "FLEX23";
			case FlexETSI:
				return "FLEXETSI";
			case Universal_IFU:
				return "Universal_IFU";
			case BBU:
				return "BBU";
			case BBU3900:
				return "BBU3900";
			case SLPU:
				return "SLPU";
			case PMU:
				return "PMU";
			case RFU:
				return "RFU";
			case BGSN:
				return "BGSN";
			case BUSN:
				return "BUSN";
			case BCTC:
				return "BCTC";
			case RBCTC:
				return "RBCTC";
			case BPSN:
				return "BPSN";
			case FAN_Subrack:
				return "FAN Subrack";
			case Power_Distribution_subrack:
				return "Power Distribution subrack";
			case Dummy_Layer:
				return "Dummy Layer";
			case OSN8800T32:
				return "OSN8800T32";
			case OSN8800T64:
				return "OSN8800T64";
			case BTS8Subrack:
				return "BTS8Subrack";
			case Monitor:
				return "Monitor";
			case FSMD:
				return "FSMD";
			case FSME:
				return "FSME";
			case UNKNOWN_Shelf:
				return "UNKNOWN Shelf";
			case OADM:
				return "OADM";
			case OSN8800T16:
				return "OSN8800T16";
			case OSN6800:
				return "OSN6800";
			default:
				return "Sub_Rack";
			}
		}
	};

	public ShelfBean(NodeCabinet cabinet, int shelfIndex, int startRu, String shelfType) {
		shelfView = new NodeShelf();
		boardBeanList = new ArrayList<BoardBean>();
		this.cabinet = cabinet;
		this.shelfIndex = shelfIndex;
		this.shelfType = shelfType;
		this.startRu = startRu;

		shelfView.setShelfType(shelfType);
		shelfView.setShelfIndex(shelfIndex);
	}

	public PossibleNodeType getNodeType() {
		return cabinet.getNode().getNodeType();
	}

	public void setNodeType(PossibleNodeType nodeType) {
		if (cabinet != null && cabinet.getNode() != null)
			cabinet.getNode().setNodeType(nodeType);
	}

	public InvNode getNode() {
		return cabinet.getNode();
	}

	public void setNode(InvNode node) {
		if (cabinet != null)
			cabinet.setNode(node);
	}

	public NodeCabinet getCabinet() {
		return cabinet;
	}

	public void setCabinet(NodeCabinet cabinet) {
		this.cabinet = cabinet;
	}

	public int getShelfIndex() {
		return shelfIndex;
	}

	public void setShelfIndex(int shelfIndex) {
		this.shelfIndex = shelfIndex;
	}

	@Override
	public String getName() {
		return shelfView.getDescription();
	}

	public void setName(String name) {
		if (shelfView != null)
			shelfView.setDescription(name);
	}

	public void setShelfType(String shelfType) {
		this.shelfType = shelfType;
	}

	public int getStartRu() {
		return startRu;
	}

	public void setStartRu(int startRu) {
		this.startRu = startRu;
	}

	public String getManufacturerName() {
		return shelfView.getManufacturerName();
	}

	public void setManufacturerName(String manufacturerName) {
		if (shelfView != null)
			shelfView.setManufacturerName(manufacturerName);
	}

	public LocalDateTime getManufacturingDate() {
		return shelfView.getManufacturingDate();
	}

	public void setManufacturingDate(LocalDateTime manufacturingDate) {
		if (shelfView != null)
			shelfView.setManufacturingDate(manufacturingDate);
	}

	public String getPartNumber() {
		return shelfView.getPartNumber();
	}

	public void setPartNumber(String partNumber) {
		if (shelfView != null)
			shelfView.setPartNumber(partNumber);
	}

	public String getSerialNumber() {
		return shelfView.getSerialNumber();
	}

	public void setSerialNumber(String serialNumber) {
		if (shelfView != null)
			shelfView.setSerialNumber(serialNumber);
	}

	public Integer getIssueNumber() {
		return shelfView.getIssueNumber();
	}

	public void setIssueNumber(Integer issueNumber) {
		if (shelfView != null)
			shelfView.setIssueNumber(issueNumber);
	}

	public String getTypeCategory() {
		return cabinet.getTypeCategory();
	}

	public NodeShelf getShelfView() {
		return shelfView;
	}

	public void setShelfView(NodeShelf shelfView) {
		this.shelfView = shelfView;
	}

	public Collection<BoardBean> getBoardBeanList() {
		return boardBeanList;
	}

	public void setBoardBeanList(Collection<BoardBean> boardBeanList) {
		this.boardBeanList = boardBeanList;
	}

	public String getKey() {

		return getKey(cabinet.getCabinetIndex(), shelfIndex);
	}

	public static String getKey(int cabinetIndex, int shelfIndex) {
		return cabinetIndex + "_" + shelfIndex;
	}

	@Override
	public String getID_NPT() {
		return shelfView.getId();
	}

	@Override
	public NodeShelf getNptView() {
		return shelfView;
	}

	@Override
	public int getCabinetIndex() {
		if (cabinet != null)
			return cabinet.getCabinetIndex();
		return cabinetIndex;
	}

	@Override
	public String toString() {
		return (getName() != null) ? getName() : shelfType + "";
	}

	public String getShelfType() {
		return shelfType;
	}

	// public void setShelfType(ShelfType shelfType) {
	// this.shelf = shelfType;
	// }
	public ShelfBean copy() {
		ShelfBean shelfBean = new ShelfBean(this.getCabinet(), this.getShelfIndex(), this.getStartRu(),
				this.getShelfType());
		shelfBean.setShelfView(this.getShelfView());
		return shelfBean;
	}

 
	public String getQualifiedName() {
		if (shelfType != null && cabinet != null && getNode() != null && getNode().getNodeType() != null
				&& getNode().getName() != null) {

			StringBuffer buffer = new StringBuffer("Shelf ");
			buffer.append(shelfType);
			buffer.append(" Sh");
			buffer.append(shelfIndex);
			buffer.append(" at ");
			buffer.append(getNode().getNodeType());
			buffer.append(" ");
			buffer.append(getNode().getName());

			return buffer.toString();
		}
		return "";
	}

}
