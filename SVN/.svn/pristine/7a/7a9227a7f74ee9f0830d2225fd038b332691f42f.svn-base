package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "UCMDB_BOARD_TYPE_SLOT_VW")
public class BoardTypeSlot {
	private String id;
	private String slot;
	private String shelfTypeId;
	private String boardTypeId;
	private String shelfTypeBoardTypeId;
	private String is_default;
	private String is_removable;
	private String starting_behind;
	private String indexonslot;

	// Getters with annotations

	@Id
	@Column(name="ID")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "SLOT")
	public String getSlot() {
		return slot;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	@Column(name = "IS_DEFAULT")
	public String getIsDefault() {
		return is_default;
	}

	public void setIsDefault(String is_default) {
		this.is_default = is_default;
	}

	@Column(name = "IS_REMOVABLE")
	public String getIsRemovable() {
		return is_removable;
	}

	public void setIsRemovable(String is_removable) {
		this.is_removable = is_removable;
	}

	@Column(name = "STARTING_BEHIND")
	public String getStartingBehind() {
		return starting_behind;
	}

	public void setStartingBehind(String starting_behind) {
		this.starting_behind = starting_behind;
	}

	@Column(name = "INDEXONSLOT")
	public String getIndexonslot() {
		return indexonslot;
	}

	public void setIndexonslot(String indexonslot) {
		this.indexonslot = indexonslot;
	}
	@Column(name="shelf_type_id")
	public String getShelfTypeId() {
		return shelfTypeId;
	}

	public void setShelfTypeId(String shelfTypeId) {
		this.shelfTypeId = shelfTypeId;
	}
	@Column(name="board_type_id")
	public String getBoardTypeId() {
		return boardTypeId;
	}

	public void setBoardTypeId(String boardTypeId) {
		this.boardTypeId = boardTypeId;
	}
	@Column(name="shelf_type_board_type_id")
	public String getShelfTypeBoardTypeId() {
		return shelfTypeBoardTypeId;
	}

	public void setShelfTypeBoardTypeId(String shelfTypeBoardTypeId) {
		this.shelfTypeBoardTypeId = shelfTypeBoardTypeId;
	}
	
}
