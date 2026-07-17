package com.nettom.ace.ucmdb.domain.model.catalog.template;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.Followed;

/**
 * @author ahello
 */
@Entity
@Table(name = "CARTRIDGETEMP")
public class InvCartRidgeTemplate extends Followed {
	private static final long serialVersionUID = 1L;

	private String cabinetTemp;
	private int shelfIndex;
	private String cartRidgeType;
	private int startRu;

	public InvCartRidgeTemplate() {
		super();
	}

	public InvCartRidgeTemplate(String id) {
		super();
		this.id = id;
	}

	@Id
	@Column(name = "cartridgeTempId", nullable = false)
	public String getId() {
		return id;
	}

	@Column(name = "cabinetTempId")
	@XmlIDREF
	public String getCabinetTemp() {
		return cabinetTemp;
	}

	public void setCabinetTemp(String cabinetTemp) {
		this.cabinetTemp = cabinetTemp;
	}

	@Column(name = "shelfIndex")
	public int getShelfIndex() {
		return shelfIndex;
	}

	public void setShelfIndex(int shelfIndex) {
		this.shelfIndex = shelfIndex;
	}

	@Column(name = "shelfTypeId")
	@XmlIDREF
	public String getCartRidgeType() {
		return cartRidgeType;
	}

	public void setCartRidgeType(String cartRidgeType) {
		this.cartRidgeType = cartRidgeType;
	}

	@Column(name = "startRu")
	public int getStartRu() {
		return startRu;
	}

	public void setStartRu(int startRu) {
		this.startRu = startRu;
	}

}