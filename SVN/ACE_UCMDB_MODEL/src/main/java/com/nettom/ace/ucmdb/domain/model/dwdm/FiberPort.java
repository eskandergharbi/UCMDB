package com.nettom.ace.ucmdb.domain.model.dwdm;

import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement.OspConnectionNodeType;
import com.nettom.ace.ucmdb.domain.model.odf.OdfCabinet;
import com.nettom.ace.ucmdb.domain.model.odf.OdfPort;

public class FiberPort extends OspPort<OdfPort> {
	
	/** default serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private OdfCabinet cabinet;
	
	public FiberPort(OdfPort srcPort, OdfCabinet cabinet) {
		super(srcPort);
		this.cabinet = cabinet;
	}
	
	@Override
	public String getPortName() {
		return srcPort.getPortName();
	}

	@Override
	public String getPortKey() {
		return cabinet.getName() + "-" + srcPort.getKey();
	}
	
	@Override
	public String getId() {
		return srcPort.getId();
	}
	
	@Override
	public OspConnectionNodeType getOspConnectionElementType() {
		return OspConnectionNodeType.OdfPort;
	}
}
