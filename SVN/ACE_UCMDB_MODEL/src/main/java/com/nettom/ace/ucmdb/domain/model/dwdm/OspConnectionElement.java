package com.nettom.ace.ucmdb.domain.model.dwdm;

import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;

/**
 * @author gmarta This class defines all the connection elements in OSP which
 *         can be connected to other from front or from back or from both sides.
 *         The connection elements are: Odf port, Mdf port, Fo Strand, Node
 *         interface(WDM port), Copper pair The front and back connection can be
 *         for: Odf port = odf port, node interface, fo strand, copper pair Node
 *         interface = odf port, mdf port, fo strand, copper pair Fo strand =
 *         odf port, node interface. Mdf port = mdf port, node interface, copper
 *         pair. Copper pair = node interface, mdf port.
 */
public abstract class OspConnectionElement extends Followed {

	/**
	 * serial id
	 */
	private static final long serialVersionUID = 1L;
	// Full front connection with the connection info
	private OspConnection frontConnection;
	// Full back connection with the connection info
	private OspConnection backConnection;

	/**
	 * Default constructor
	 */
	public OspConnectionElement() {
		super();
	}

	public abstract OspConnectionNodeType getConnectionNodeType();

	@Transient
	public String getConnectionDescription() {
		return toString();
	}

	public static enum OspConnectionNodeType {
		NodeInterface, OdfPort, MdfPort, FoStrand, CopperPair, CoaxPair;

		public String toString() {
			switch (this) {
			case NodeInterface:
				return "NodeInterface";
			case OdfPort:
				return "OdfPort";
			case MdfPort:
				return "MdfPort";
			case FoStrand:
				return "FoStrand";
			case CopperPair:
				return "CopperPair";
			case CoaxPair:
				return "CoaxPair";
			default:
				return "";
			}
		}
	}

	@Transient
	public OspConnection getFrontConnection() {
		return frontConnection;
	}

	public void setFrontConnection(OspConnection frontConnection) {
		this.frontConnection = frontConnection;
	}

	@Transient
	public OspConnection getBackConnection() {
		return backConnection;
	}

	public void setBackConnection(OspConnection backConnection) {
		this.backConnection = backConnection;
	}

	@Transient
	public String getFrontConnectionId() {
		if (frontConnection != null) {
			if (frontConnection.getElement1Id().equals(id))
				return frontConnection.getElement2Id();
			if (frontConnection.getElement2Id().equals(id))
				return frontConnection.getElement1Id();
		}
		return null;
	}

	@Transient
	public String getBackConnectionId() {
		if (backConnection != null) {
			if (backConnection.getElement1Id().equals(id))
				return backConnection.getElement2Id();
			if (backConnection.getElement2Id().equals(id))
				return backConnection.getElement1Id();
		}
		return null;
	}

	@Transient
	public OspConnectionNodeType getFrontConnectionType() {
		if (frontConnection != null) {
			if (frontConnection.getElement1Id().equals(id))
				return frontConnection.getElement2Type();
			if (frontConnection.getElement2Id().equals(id))
				return frontConnection.getElement1Type();
		}
		return null;
	}

	@Transient
	public OspConnectionNodeType getBackConnectionType() {
		if (backConnection != null) {
			if (backConnection.getElement1Id().equals(id))
				return backConnection.getElement2Type();
			if (backConnection.getElement2Id().equals(id))
				return backConnection.getElement1Type();
		}
		return null;
	}
}
