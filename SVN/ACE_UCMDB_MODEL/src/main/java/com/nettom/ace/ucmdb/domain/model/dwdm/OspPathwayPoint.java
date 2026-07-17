package com.nettom.ace.ucmdb.domain.model.dwdm;



import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.Followed;




@Entity
@Table(name = "OSPPATHWAYPOINTS")
public class OspPathwayPoint extends Followed{

	/**
	 * 
	 */
    private static final long serialVersionUID = 1L;
	
    private Double x;
    private Double y;
    
    private int index;
    
    private String  ospPathway;
    
    public OspPathwayPoint() {
    	
    }
    
    public OspPathwayPoint(Double x, Double y) {
	    this.x = x;
	    this.y = y;
    }

    
	@Override
    public String toString() {
	    return "(" + x + "; " + y + ")";
    }

	@Id
	@Column(name = "id")
	public String getId() {
		return super.getId();
	}

    @Column(name = "x")
	public Double getX() {
		return x;
	}

	public void setX(Double x) {
		this.x = x;
	}

	@Column(name = "y")
	public Double getY() {
		return y;
	}

	public void setY(Double y) {
		this.y = y;
	}

	@Column(name = "counter")
	public int getIndex() {
		return index;
	}

	public void setIndex(int index) {
		this.index = index;
	}
	
	@Column(name = "osppathwayId")
	@XmlIDREF
	public String getOspPathway() {
		return ospPathway;
	}

	public void setOspPathway(String ospPathway) {
		this.ospPathway = ospPathway;
	}
    
}
