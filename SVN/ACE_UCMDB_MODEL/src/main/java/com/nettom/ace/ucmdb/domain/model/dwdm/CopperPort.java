package com.nettom.ace.ucmdb.domain.model.dwdm;

import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement.OspConnectionNodeType;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinet;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfPort;

public class CopperPort extends OspPort<MdfPort> {
	
	/** default serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private MdfCabinet cabinet;
	
	public CopperPort(MdfPort srcPort, MdfCabinet cabinet) {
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
		return OspConnectionNodeType.MdfPort;
	}
}
