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
@Table(name = "CARTRIDGESHELFTEMP")
public class InvCartRidgeShelfTemplate extends Followed {

	private static final long serialVersionUID = 1L;

	private String cartRidgeTemp;
	private int indexOnCartRidge;
	protected String shelfType;

	public InvCartRidgeShelfTemplate() {
		super();
	}

	public InvCartRidgeShelfTemplate(String id) {
		super();
		this.id = id;
	}

	@Id
	@Column(name = "cartridgeshelfTempId", nullable = false)
	public String getId() {
		return id;
	}

	@Column(name = "cartridgeTempId")
	@XmlIDREF
	public String getCartRidgeTemp() {
		return cartRidgeTemp;
	}

	public void setCartRidgeTemp(String cartRidgeTemp) {
		this.cartRidgeTemp = cartRidgeTemp;
	}

	@Column(name = "indexoncartridge")
	public int getIndexOnCartRidge() {
		return indexOnCartRidge;
	}

	public void setIndexOnCartRidge(int indexOnCartRidge) {
		this.indexOnCartRidge = indexOnCartRidge;
	}

	@Column(name = "shelfTypeId")
	@XmlIDREF
	public String getShelfType() {
		return shelfType;
	}

	public void setShelfType(String shelfType) {
		this.shelfType = shelfType;
	}

}
