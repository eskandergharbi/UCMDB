package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;

/**
 * @author ahello
 */
@Entity
public class NodeCartRidgeShelf extends NodeShelfCommon implements IElementWithAdditionalInfo{
	private static final long serialVersionUID = 1L;

	private Integer indexOnCartRidge;
	private String cartRidge;

	@Column(name = "indexOnCartRidge", nullable = false)
	public Integer getIndexOnCartRidge() {
		return indexOnCartRidge;
	}

	public void setIndexOnCartRidge(Integer indexOnCartRidge) {
		this.indexOnCartRidge = indexOnCartRidge;
	}

	@Column(name = "cartridgeshelfid")
	@XmlIDREF
	public String getCartRidge() {
		return cartRidge;
	}

	public void setCartRidge(String cartRidge) {
		this.cartRidge = cartRidge;
	}

	@Transient
	public String getCabinet() {

		return cartRidge;
	}

	@Override
	@Transient
	public String getElementName() {
		 return getDescription();
	}

	@Override
	@Transient
	public String getElementId() {
		return  getId();
	}

}
