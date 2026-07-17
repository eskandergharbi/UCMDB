package com.nettom.ace.ucmdb.domain.model.catalog.template;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "BOARDTEMP")
public class InvBoardTemplate extends Followed {

	private static final long serialVersionUID = 1L;

	private String shefTemp;
	private String cartRidgeShelfTemplate;
	private int slot;
	private int indexOnSlot;
	private String boardType;

	public InvBoardTemplate() {
		super();
	}

	public InvBoardTemplate(String id) {
		super();
		this.id = id;
	}

	@Id
	@Column(name = "boardtempId", nullable = false)
	public String getId() {
		return id;
	}

	@Column(name = "shelfTempId")
	@XmlIDREF
	public String getShefTemp() {
		return shefTemp;
	}

	public void setShefTemp(String shefTemp) {
		this.shefTemp = shefTemp;
	}

	@Column(name = "cartridgeshelfTempId")
	@XmlIDREF
	public String getCartRidgeShelfTemplate() {
		return cartRidgeShelfTemplate;
	}

	public void setCartRidgeShelfTemplate(String cartRidgeShelfTemplate) {
		this.cartRidgeShelfTemplate = cartRidgeShelfTemplate;
	}

	@Column(name = "slot")
	public Integer getSlot() {
		return slot;
	}

	public void setSlot(int slot) {
		this.slot = slot;
	}

	@Column(name = "indexOnSlot")
	public int getIndexOnSlot() {
		return indexOnSlot;
	}

	public void setIndexOnSlot(int indexOnSlot) {
		this.indexOnSlot = indexOnSlot;
	}

	@Column(name = "boardtypeid")
	@XmlIDREF
	public String getBoardType() {
		return boardType;
	}

	public void setBoardType(String boardType) {
		this.boardType = boardType;
	}

}
