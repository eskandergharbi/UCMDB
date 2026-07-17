package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
public class VirtualInterface extends AbstractInterface {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	private String nodeId;
	private PossibleNodeType nodeType;
	private String versionId;

	public enum VirtualInterfaceName {
		MANAGEMENT1(1), MANAGEMENT2(2), UNKNOWN(-1);

		@SuppressWarnings("unused")
		private int value;

		VirtualInterfaceName(int value) {
			this.value = value;
		}

		public static VirtualInterfaceName fromInt(int value) {
			switch (value) {
			case 1:
				return MANAGEMENT1;
			case 2:
				return MANAGEMENT2;
			default:
				return UNKNOWN;
			}
		}

		public String toString() {
			switch (this) {
			case MANAGEMENT1:
				return "MANAGEMENT1";
			case MANAGEMENT2:
				return "MANAGEMENT2";
			case UNKNOWN:
				return "UNKNOWN";
			}
			return "UNKNOWN";
		}
	}

	public VirtualInterface() {
		super();
	}

	public VirtualInterface(String id) {
		super();
		this.id = id;
	}

	public VirtualInterface(String id, String nodeId, PossibleNodeType nodeType) {
		super();
		this.id = id;
		this.nodeId = nodeId;
		this.nodeType = nodeType;
	}

	@Column(name = "NodeId")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "NodeType")
	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	@Column(name = "versionId")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Transient
	public boolean isLoopBack() {
		return false;
	}

	@Override
	@Transient
	public String getElementName() {
		return getInterfaceName();
	}

	@Override
	@Transient
	public String getElementId() {
		return getId();
	}
}
