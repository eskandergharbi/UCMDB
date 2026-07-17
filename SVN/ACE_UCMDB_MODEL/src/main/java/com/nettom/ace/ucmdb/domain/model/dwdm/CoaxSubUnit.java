package com.nettom.ace.ucmdb.domain.model.dwdm;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlIDREF;


@Entity
@Table(name = "COAX_SUB_UNIT")
public class CoaxSubUnit extends CableTube implements Comparable<CoaxSubUnit> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	// Fields

		private String cable;
		// Constructors

		/** default constructor */
		public CoaxSubUnit() {
		}

		/** minimal constructor */
		public CoaxSubUnit(String id) {
			this.id = id;
		}

		/** full constructor */
		public CoaxSubUnit(String id, String cable, String name,
				String colorStr) {
			this.id = id;
			this.cable = cable;
			this.name = name;
			this.colorStr = colorStr;
		}

		// Property accessors
		@Id
		@Column(name = "ID")
		public String getId() {
			return this.id;
		}

		public void setId(String id) {
			this.id = id;
		}

		@Column(name = "COAX_ID")
		@XmlIDREF
		public String getCable() {
			return this.cable;
		}

		public void setCable(String cable) {
			this.cable = cable;
		}

		@Column(name = "NAME")
		public String getName() {
			return this.name;
		}

		public void setName(String name) {
			this.name = name;
		}

		@Column(name = "COLORSTR")
		public String getColorStr() {
			return this.colorStr;
		}

		public void setColorStr(String colorStr) {
			this.colorStr = colorStr;
		}
		
		@Override
		public String toString() {
			return name;
		}

		@Override
		public int compareTo(CoaxSubUnit o) {
			if(o != null && o.getName() != null && this.getName() != null)
			{
				return this._compareNames(getName() ,o.getName());
			}
			return 0;
		}
		
		private int _compareNames(String name1, String name2){
		  	if(name1!=null && name2!=null){
		  		String nb1 = name1.substring(name1.lastIndexOf("_")+1, name1.length());
		  		String nb2 = name2.substring(name2.lastIndexOf("_")+1, name2.length());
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

