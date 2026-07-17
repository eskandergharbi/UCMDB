package com.nettom.ace.ucmdb.domain.model.catalog;

import java.io.Serializable;

public class BoardTypeTranceiverId implements Serializable {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String boardTypeId;
    private String tranceiverId;

    public BoardTypeTranceiverId() {}

    public BoardTypeTranceiverId(String boardTypeId, String tranceiverId) {
        this.boardTypeId = boardTypeId;
        this.tranceiverId = tranceiverId;
    }

    // equals & hashCode are mandatory!
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BoardTypeTranceiverId)) return false;
        BoardTypeTranceiverId that = (BoardTypeTranceiverId) o;
        return boardTypeId.equals(that.boardTypeId) &&
               tranceiverId.equals(that.tranceiverId);
    }

    @Override
    public int hashCode() {
        return boardTypeId.hashCode() * 31 + tranceiverId.hashCode();
    }

    // getters and setters
    public String getBoardTypeId() { return boardTypeId; }
    public void setBoardTypeId(String boardTypeId) { this.boardTypeId = boardTypeId; }
    public String getTranceiverId() { return tranceiverId; }
    public void setTranceiverId(String tranceiverId) { this.tranceiverId = tranceiverId; }
}
