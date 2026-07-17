// com.nettom.ace.ucmdb.ui.form.NeAssociationDto.java
package com.nettom.ace.ucmdb.ui.form;

import java.io.Serializable;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.customer.InvCustomer;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.InvServiceAccount;
import com.nettom.ace.ucmdb.domain.model.slaconfiguration.InvSlaConfiguration;
import com.nettom.ace.ucmdb.domain.model.view.network.InvConfiguredRing;

public class NeAssociationDto implements Serializable {

    private String nodeId;
    private String versionId;
    private String nodeType;   // ou PossibleNodeType si tu préfères garder l'objet

    private InvCustomer customer;
    private List<InvServiceAccount> serviceAccounts;
    private InvConfiguredRing configuredRing;
    private InvSlaConfiguration slaConfiguration;

    // Getters & Setters (générés ou écrits à la main)
    public String getNodeId() { return nodeId; }
    public void setNodeId(String nodeId) { this.nodeId = nodeId; }

    public String getVersionId() { return versionId; }
    public void setVersionId(String versionId) { this.versionId = versionId; }

    public String getNodeType() { return nodeType; }
    public void setNodeType(String nodeType) { this.nodeType = nodeType; }

    public InvCustomer getCustomer() { return customer; }
    public void setCustomer(InvCustomer customer) { this.customer = customer; }



    public List<InvServiceAccount> getServiceAccounts() {
		return serviceAccounts;
	}
	public void setServiceAccounts(List<InvServiceAccount> serviceAccounts) {
		this.serviceAccounts = serviceAccounts;
	}
	public InvConfiguredRing getConfiguredRing() { return configuredRing; }
    public void setConfiguredRing(InvConfiguredRing configuredRing) { this.configuredRing = configuredRing; }

    public InvSlaConfiguration getSlaConfiguration() { return slaConfiguration; }
    public void setSlaConfiguration(InvSlaConfiguration slaConfiguration) { this.slaConfiguration = slaConfiguration; }
}
