package com.nettom.ace.ucmdb.domain.model.dwdm;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "FOBUFFERTUBE")
public class FoBufferTube extends CableTube implements Comparable<FoBufferTube> {
	
	private static final long serialVersionUID = 1L;
	

	private String cable;
	
	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	

	@Column(name = "COLORSTR")
	public String getColorStr() {
		return colorStr;
	}
	
	public void setColorStr(String colorStr) {
		this.colorStr = colorStr;
	}
	
	@Column(name = "NAME")
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "cableId")
	public String getCable() {
		return cable;
	}
	
	public void setCable(String cable) {
		this.cable = cable;
	}
	
	@Override
	public String toString() {
		return name;
	}

	@Override
	public int compareTo(FoBufferTube o) {
		if(o!=null)
			return this._compareNames(this.getName(),o.getName());
		return 0;
	}
	
	private int _compareNames(String name1, String name2){
	  	if(name1!=null && name2!=null){
	  		String nb1 = name1.substring(name1.lastIndexOf("e")+1, name1.length());
	  		String nb2 = name2.substring(name2.lastIndexOf("e")+1, name2.length());
	  		try 
	  		{
	  			Integer number1 = Integer.parseInt(nb1.trim());
	  			Integer number2 = Integer.parseInt(nb2.trim());
	  		    if(number1==number2)
	  		    	return 0;
	  		    else
	  		    	if(number1<number2)
	  		    		return -1;
	  		    	else
	  		    		return 1;
	  		}
	  		catch (Exception e)
	  		{
			
	  		}
	  	}
	  	return 0;
	}

}
