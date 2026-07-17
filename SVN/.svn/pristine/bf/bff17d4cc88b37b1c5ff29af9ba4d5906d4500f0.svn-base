package com.nettom.ace.ucmdb.domain.model.catalog;
 
import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;

@Table(name="BOARDTYPE_TRANCEIVER")
@IdClass(BoardTypeTranceiverId.class)
@Entity
public class BoardTypeTranceiver implements Serializable  {
	 
	    private static final long serialVersionUID = 1L;

	    @Id
	    @Column(name="BOARDTYPE_ID")
	    private String boardTypeId;

	    @Id
	    @Column(name="TRANCEIVER_ID")
	    private String tranceiverId;

	    // other fields if needed

	    public String getBoardTypeId() {
	        return boardTypeId;
	    }

	    public void setBoardTypeId(String boardTypeId) {
	        this.boardTypeId = boardTypeId;
	    }

	    public String getTranceiverId() {
	        return tranceiverId;
	    }

	    public void setTranceiverId(String tranceiverId) {
	        this.tranceiverId = tranceiverId;
	    }

	}
