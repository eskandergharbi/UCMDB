package com.nettom.ace.ucmdb.domain.model.routingprotocol;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;

@Entity
public class IpVrfRecord extends IPRoutingTableRecord implements Serializable {

	private static final long serialVersionUID = 1L;

	private String vpnId;

	@Column(name = "vpnid")
	public String getVpnId() {
		return vpnId;
	}

	public void setVpnId(String vpnId) {
		this.vpnId = vpnId;
	}

	@Override
	protected void computeImportableId() {
		try {
			String nodeId = getNodeId();
			String vpnId = getVpnId();
			int recordNbr = getRecordOrder();

			if (nodeId != null && vpnId != null) {
				StringBuffer sb = new StringBuffer(nodeId);
				sb.append("_");
				if (vpnId.contains("/")) {
					String s = vpnId.substring(0, vpnId.indexOf("/"));
					if (s.trim().length() > 0) {
						vpnId = s;
					}
				}
				sb.append(vpnId).append("_").append(recordNbr);
				setId(sb.toString());
			}
		} catch (Exception e) {
			// nothing to do}
		}
	}
}
