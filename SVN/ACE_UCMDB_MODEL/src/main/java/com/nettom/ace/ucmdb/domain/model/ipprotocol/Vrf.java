package com.nettom.ace.ucmdb.domain.model.ipprotocol;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

@Entity
public class Vrf extends IpInterfaceProtocol {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	protected String vpn;
	protected String policy;// This shall be filled only if the selected VPN is L2 VPN Martini

	public Vrf() {
		super();
	}

	public Vrf(String generateId) {
		super(generateId);
	}

	@Column(name = "vpnid")
	public String getVpn() {
		return vpn;
	}

	public void setVpn(String vpn) {
		this.vpn = vpn;
	}

	@Column(name = "policy")
	public String getPolicy() {
		return policy;
	}

	public void setPolicy(String policy) {
		this.policy = policy;
	}

	@Transient
	@XmlTransient
	public String getInterfaceKey() {
		if (logicalInterfacename != null)
			return logicalInterfacename;
		else if (slotIndex != null && indexOnSlot != null && portIndex != null) {
			String interfaceKey = slotIndex + "/" + indexOnSlot + "/" + portIndex;
			if (subInterfaceIndex != null)
				interfaceKey += "." + subInterfaceIndex;
			return interfaceKey;
		}
		return "";
	}

}
