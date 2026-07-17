package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;


@Entity
@Table(name = "XPICLINKTRAFFIC")
public class XpicLinkTraffic extends Followed {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	private String trLinkId;
	private String tributary;
	private String nodeBoard1Id;
	private String nodeBoard2Id;
	private String versionId;

	public XpicLinkTraffic(String id) {
		super(id);
	}

	public XpicLinkTraffic() {
		super();
	}

	@Override
	@Id
	@Column(name = "id", nullable = false)
	public String getId() {
		return this.id;
	}

	@Override
	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "trlinkid")
	public String getTrLinkId() {
		return trLinkId;
	}

	public void setTrLinkId(String trLinkId) {
		this.trLinkId = trLinkId;
	}

	@Column(name = "tributary")
	public String getTributary() {
		return tributary;
	}

	public void setTributary(String tributary) {
		this.tributary = tributary;
	}

	@Column(name = "versionid")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "nodeboard1id")
	public String getNodeBoard1Id() {
		return nodeBoard1Id;
	}

	public void setNodeBoard1Id(String nodeBoard1Id) {
		this.nodeBoard1Id = nodeBoard1Id;
	}

	@Column(name = "nodeboard2id")
	public String getNodeBoard2Id() {
		return nodeBoard2Id;
	}

	public void setNodeBoard2Id(String nodeBoard2Id) {
		this.nodeBoard2Id = nodeBoard2Id;
	}
}
