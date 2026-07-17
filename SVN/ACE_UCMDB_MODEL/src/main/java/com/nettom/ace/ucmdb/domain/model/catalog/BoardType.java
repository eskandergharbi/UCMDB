package com.nettom.ace.ucmdb.domain.model.catalog;


import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.BoardLogicalRole;

@Entity
@Table(name = "UCMDB_BOARD_TYPE_VW")
public class BoardType {

  
    private String id;

    private String boardTypeId;
    private String boardTypeCode;
    private String description;
    private String nodeType;
    private String displayDescription;
    private String startingIndex;
    private String height;
    private String width;
    private String shelfTypeId;

	private boolean supportPmp = false;
	private boolean xpicSupport = false;
	private Boolean isMplsCapable = false, isVoiceCapable = true, isDataCapable = true, isIPTVCapable=true;
	
	private Float power;
	private DTypeBoardType dtype;
	//Added By Abed
	private BoardLogicalRole role;
	@Id
	@Column(name = "ID")
    public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "BOARD_TYPE_ID")
    public String getBoardTypeId() {
        return boardTypeId;
    }

    public void setBoardTypeId(String board_type_id) {
        this.boardTypeId = board_type_id;
    }

    @Column(name = "BOARD_TYPE_CODE")
    public String getBoardTypeCode() {
        return boardTypeCode;
    }

    public void setBoardTypeCode(String board_type_code) {
        this.boardTypeCode = board_type_code;
    }

    @Column(name = "DESCRIPTION")
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Column(name = "NODE_TYPE")
    public String getNodeType() {
        return nodeType;
    }

    public void setNodeType(String node_type) {
        this.nodeType = node_type;
    }

    @Column(name = "DISPLAY_DESCRIPTION")
    public String getDisplayDescription() {
        return displayDescription;
    }

    public void setDisplayDescription(String displayDescription) {
        this.displayDescription = displayDescription;
    }

    @Column(name = "STARTING_INDEX")
    public String getStartingIndex() {
        return startingIndex;
    }

    public void setStartingIndex(String starting_index) {
        this.startingIndex = starting_index;
    }

    @Column(name = "HEIGHT")
    public String getHeight() {
        return height;
    }

    public void setHeight(String height) {
        this.height = height;
    }

    @Column(name = "WIDTH")
    public String getWidth() {
        return width;
    }

    public void setWidth(String width) {
        this.width = width;
    }
    @Column(name = "ispmp")
	public boolean isSupportPmp() {
		return supportPmp;
	}
	
	public void setSupportPmp(boolean supportPmp) {
		this.supportPmp = supportPmp;
	}
	
	@Column(name = "hasXpic")
	public boolean isXpicSupport() {
		return xpicSupport;
	}
	
	public void setXpicSupport(boolean xpicSupport) {
		this.xpicSupport = xpicSupport;
	}

	@Column(name = "power")
	public Float getPower() {
		return power;
	}
	
	public void setPower(Float power) {
		this.power = power;
	}
	
	//Added By Abed
	@Transient
	public BoardLogicalRole getLogicalRole() {
		return role;
	}

	public String getShelfTypeId() {
		return shelfTypeId;
	}

	public void setShelfTypeId(String shelfTypeId) {
		this.shelfTypeId = shelfTypeId;
	}
	
	public void setDtype(DTypeBoardType dTypeBoardType) {
		this.dtype = dTypeBoardType;
	}
	
	@Column(name="dtype")
	@Enumerated(EnumType.STRING)
	public DTypeBoardType getDtype() {
		return dtype;
	}
	@Column(name = "MPLS_CAPABILITY")
	public Boolean getIsMplsCapable() {
		return isMplsCapable;
	}

	public void setIsMplsCapable(Boolean isMplsCapable) {
		this.isMplsCapable = isMplsCapable;
	}

	

	@Column(name="VOICE_CAPABILITY")
	public Boolean getIsVoiceCapable() {
		return isVoiceCapable;
	}

	public void setIsVoiceCapable(Boolean isVoiceCapable) {
		this.isVoiceCapable = isVoiceCapable;
	}

	@Column(name="DATA_CAPABILITY")
	public Boolean getIsDataCapable() {
		return isDataCapable;
	}

	public void setIsDataCapable(Boolean isDataCapable) {
		this.isDataCapable = isDataCapable;
	}

	@Column(name="IPTV_CAPABILITY")
	public Boolean getIsIPTVCapable() {
		return isIPTVCapable;
	}

	public void setIsIPTVCapable(Boolean isIPTVCapable) {
		this.isIPTVCapable = isIPTVCapable;
	}
	
	
}
