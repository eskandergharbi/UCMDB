package com.nettom.ace.ucmdb.domain.model.dwdm;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.NptObject;

@Entity
@Table(name = "FOSTRAND")
public class FoStrand extends TubePair<FoBufferTube> implements NptObject<FoStrand> {

	private static final long serialVersionUID = 1L;

	private String trLinkId;
	private String cableTube;

	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "NAME")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "COLORSTR")
	public String getColorStr() {
		return colorStr;
	}

	public void setColorStr(String colorStr) {
		this.colorStr = colorStr;
	}

	@Column(name = "OPERATIONALSTATUS")
	public String getOperationalStatus() {
		return operationalStatus;
	}

	public void setOperationalStatus(String operationalStatus) {
		this.operationalStatus = operationalStatus;
	}

	@Column(name = "INFO")
	public String getInfo() {
		return info;
	}

	public void setInfo(String info) {
		this.info = info;
	}

	@Column(name = "TRLINKID")
	public String getTrLinkId() {
		return trLinkId;
	}

	public void setTrLinkId(String trLinkId) {
		this.trLinkId = trLinkId;
	}

	@Column(name = "TUBEID")
	public String getCableTube() {
		return cableTube;
	}

	public void setCableTube(String cableTube) {
		this.cableTube = cableTube;
	}

	@Override
	public int compareTo(Object o) {
		return this._compareNames(this.getName(), ((FoStrand) o).getName());
	}

	private int _compareNames(String name1, String name2) {
		if (name1 != null && name2 != null) {
			String nb1 = name1.substring(name1.lastIndexOf("d") + 1, name1.length());
			String nb2 = name2.substring(name2.lastIndexOf("d") + 1, name2.length());
			try {
				Integer number1 = Integer.parseInt(nb1.trim());
				Integer number2 = Integer.parseInt(nb2.trim());

				if (number1 == number2)
					return 0;
				else if (number1 < number2)
					return -1;
				else
					return 1;
			} catch (Exception e) {

			}
		}
		return 0;
	}

	@Transient
	public OspConnectionNodeType getConnectionNodeType() {
		return OspConnectionNodeType.FoStrand;
	}

	 

	@Override
	@Transient
	public String getID_NPT() {
		return getId();
	}

	@Override
	@Transient
	public FoStrand getNptView() {
		return this;
	}

	@Override
	@Transient
	public String getEntryName() {
		return getName();
	}

	@Override
	@Transient
	public String getNptName() {
		return getName();
	}

	@Override
	public void setCableTube(FoBufferTube cableTube) {
		// TODO Auto-generated method stub

	}
}
