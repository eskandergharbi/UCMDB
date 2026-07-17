package com.nettom.ace.ucmdb.domain.model.dwdm;

import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement.OspConnectionNodeType;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;

public class ActivePort extends OspPort<NodeInterfaceBean> {
	
	/** default serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	public ActivePort(NodeInterfaceBean srcPort) {
		super(srcPort);
	}
	
	@Override
	public String getPortName() {
		return srcPort.getNodeInterfaceName();
	}
	
	@Override
	public String getPortKey() {
		return srcPort.getKey();
	}
	
	@Override
	public String getId() {
		return srcPort.getConnectionFormatId();
	}

	@Override
	public OspConnectionNodeType getOspConnectionElementType() {
		return OspConnectionNodeType.NodeInterface;
	}
}
