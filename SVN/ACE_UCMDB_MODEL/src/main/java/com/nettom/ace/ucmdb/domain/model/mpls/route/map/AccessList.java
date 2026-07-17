package com.nettom.ace.ucmdb.domain.model.mpls.route.map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlSeeAlso;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterConnector;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.IpAction;

@Entity
@Table(name = "ACCESSLIST")
@XmlSeeAlso(value = { StandardAccessList.class, IpStandardAccessList.class, ExtendedAccessList.class,
		IpExtendedAccessList.class })
public class AccessList extends NepObject {

	private static final long serialVersionUID = 1L;

	private String nodeId;
	private String identifier;
	private Integer sequence;
	private IpAction action;
	private DataStatus status;
	private String description;
	private String versionId;
	private String srcIp;
	private String srcMask;
	private Boolean any = false;
	protected ImporterConnector importerConnector;

	@Column(name = "accesslistid")
	@Id
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "nodeid")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "identifier")
	public String getIdentifier() {
		return identifier;
	}

	public void setIdentifier(String identifier) {
		this.identifier = identifier;
	}

	@Column(name = "sequence")
	public Integer getSequence() {
		return sequence;
	}

	public void setSequence(Integer sequence) {
		this.sequence = sequence;
	}

	@Column(name = "action")
	@Enumerated(EnumType.STRING)
	public IpAction getAction() {
		return action;
	}

	public void setAction(IpAction action) {
		this.action = action;
	}

	@Column(name = "status")
	@Enumerated(EnumType.STRING)
	public DataStatus getStatus() {
		return status;
	}

	public void setStatus(DataStatus status) {
		this.status = status;
	}

	@Column(name = "description")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Column(name = "versionid")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "srcip")
	public String getSrcIp() {
		return srcIp;
	}

	public void setSrcIp(String srcIp) {
		this.srcIp = srcIp;
	}

	@Column(name = "srcmask")
	public String getSrcMask() {
		return srcMask;
	}

	public void setSrcMask(String srcMask) {
		this.srcMask = srcMask;
	}

	@Column(name = "isany")
	public Boolean getAny() {
		return any;
	}

	public void setAny(Boolean isAny) {
		this.any = isAny;
	}

	@Transient
	public ImporterConnector getImporterConnector() {
		return importerConnector;
	}

	public void setImporterConnector(ImporterConnector importerConnector) {
		this.importerConnector = importerConnector;
	}

	@Override
	protected void computeImportableId() {
		try {
			StringBuilder builder = new StringBuilder();
			builder.append("");
			if (nodeId != null) {
				builder.append(nodeId);
				builder.append(",");
			}
			if (identifier != null) {
				builder.append(identifier);
				builder.append(", ");
			}
			if (sequence != null) {
				builder.append(sequence);
				builder.append(", ");
			}
			if (action != null) {
				builder.append(action);
				builder.append(", ");
			}
			if (status != null) {
				builder.append(status);
				builder.append(", ");
			}
			if (description != null) {
				builder.append(description);
				builder.append(", ");
			}
			if (versionId != null) {
				builder.append(versionId);
				builder.append(", ");
			}
			if (srcIp != null) {
				builder.append(srcIp);
				builder.append(", ");
			}
			if (srcMask != null) {
				builder.append(srcMask);
				builder.append(", ");
			}
			if (any != null) {
				builder.append(any);
				builder.append(", ");
			}
			if (importerConnector != null) {
				builder.append(importerConnector);
			}
			setId(builder.toString());
		} catch (Exception e) {

		}
	}
}
